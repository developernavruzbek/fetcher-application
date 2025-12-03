package org.example.fetcherapplication

import org.aspectj.lang.ProceedingJoinPoint
import org.aspectj.lang.annotation.Around
import org.aspectj.lang.annotation.Aspect
import org.slf4j.LoggerFactory
import org.springframework.stereotype.Component

@Target(AnnotationTarget.FUNCTION)
@Retention(AnnotationRetention.RUNTIME)
annotation class MeasureExecutionTime


@Aspect
@Component
class ExecutionTimeAspect {

    @Around("@annotation(MeasureExecutionTime)")
    fun measure(joinPoint: ProceedingJoinPoint): Any {
        val start = System.currentTimeMillis()
        val result = joinPoint.proceed()
        val end = System.currentTimeMillis()
        println("Method ${joinPoint.signature.toShortString()} executed in ${end - start} ms")
        return result
    }
}


