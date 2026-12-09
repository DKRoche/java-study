package com.itheima.aop;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.Signature;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

/*
AOP切面类，在不修改原有业务代码的情况下，为 Controller 层的方法统一记录执行耗时*/
@Slf4j
@Component  //把当前类交给Spring loC容器管理，组件扫描，创建bean
                    //项目中引入第三方依赖的，使用@Bean 注解
@Aspect     //进一步声明该类是一个切面，在bean外面包一层动态代理
public class TimeAspect {

    @Around("execution(* com.itheima.controller.*.*(..))")  //切入点表达式，指定接口的实现类方法，其它四种通知使用
    public Object recordTime(ProceedingJoinPoint joinPoint) throws Throwable {  //@Around通知使用 连接点JoinPoint
        //1.记录开始时间
        long begin = System.currentTimeMillis();

        //2.调用原始方法运行,把com.itheima.controller里的实体类 套入到这个方法类里面
        String className = joinPoint.getTarget().getClass().getName();// 获取目标类名
        Signature signature = joinPoint.getSignature();// 获取目标方法签名
        String methodName = joinPoint.getSignature().getName();// 获取目标方法名
        Object[] args = joinPoint.getArgs();// 获取目标方法运行参数
        Object result = joinPoint.proceed();// 执行原始方法，获取返回值（环绕通知）

        //3.记录结束时间，计算方法耗时
        long end = System.currentTimeMillis();
        log.info(joinPoint.getSignature() +"Time taken: {} ms", end - begin);

        return result;
    }

}
