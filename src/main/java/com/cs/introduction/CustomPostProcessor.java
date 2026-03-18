package com.cs.introduction;

import com.cs.introduction.PaymentService;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.BeanFactory;
import org.springframework.beans.factory.BeanFactoryAware;
import org.springframework.beans.factory.config.DestructionAwareBeanPostProcessor;
import org.springframework.beans.factory.config.BeanPostProcessor;
import org.springframework.beans.factory.config.ConfigurableListableBeanFactory;
import org.springframework.context.ApplicationListener;
import org.springframework.context.event.ContextClosedEvent;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

@Component
public class CustomPostProcessor implements DestructionAwareBeanPostProcessor, BeanPostProcessor, BeanFactoryAware, ApplicationListener<ContextClosedEvent> {

    private ConfigurableListableBeanFactory beanFactory;
    private final List<Object> prototypeBeans = new CopyOnWriteArrayList<>();

    // Remove manual destroy call to avoid duplicate invocation for container-managed singletons.
    @Override
    public void postProcessBeforeDestruction(Object bean, String beanName) throws BeansException {
        // intentionally left blank - let the container invoke @PreDestroy / DisposableBean for singletons
    }

    @Override
    public Object postProcessAfterInitialization(Object bean, String beanName) throws BeansException {
        // track prototype-scoped PaymentService instances so we can destroy them on context close
        if (bean instanceof PaymentService && beanFactory != null && beanFactory.isPrototype(beanName)) {
            prototypeBeans.add(bean);
        }
        return bean;
    }

    @Override
    public void setBeanFactory(BeanFactory beanFactory) throws BeansException {
        if (beanFactory instanceof ConfigurableListableBeanFactory) {
            this.beanFactory = (ConfigurableListableBeanFactory) beanFactory;
        }
    }

    @Override
    public void onApplicationEvent(ContextClosedEvent event) {
        // call destroy on all tracked prototype instances
        for (Object bean : prototypeBeans) {
            if (bean instanceof PaymentService) {
                ((PaymentService) bean).destroy();
            }
        }
        prototypeBeans.clear();
    }
}
