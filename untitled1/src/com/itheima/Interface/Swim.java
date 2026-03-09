package com.itheima.Interface;

//接口中：
//      成员变量只能是常量，默认修饰符public static final
//      构造方法没有
//      成员方法只能是抽象方法，默认修饰符public abstract
//接口和接口也可以继承，或多继承，如果实现类实现了最下层的接口，那么就需要重写所有的抽象
public interface Swim {
    int AGE = 99;
    public abstract void swim();
}
