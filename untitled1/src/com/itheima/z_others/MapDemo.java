package com.itheima.z_others;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/*
双列集合：一次存一对数据（键值对对象/Entry对象） 键和值，键不能重复，值可以重复，键和值一一对应
        Map是双列集合的顶层接口，特性由键决定，无序，不重复，无索引
                            HashMap；采用哈希表存储数据(数组 + 链表 + 红黑树)
                            TreeMap：底层基于红黑树实现排序  可排序，不重复，无索引
*/
public class MapDemo {
    public static void main(String[] args) {
/*
        V put(K key, V value)               添加元素
        V remove(Object key)                根据键删除键值元素
        void clear()                        移除所有键值对对象
        boolean containsKey(Object key)     判断集合是否包含指定的对象
        boolean containsValue(Object value) 判断集合是否包含指定的值
        boolean isEmpty()                   判断集合是否为空
        int size()                          集合的长度
*/

        Map<String,String> m = new HashMap();

        m.put("苹果","5");
        m.put("梨子","7");
        m.put("苹果","10");//覆盖原来的数据
        System.out.println(m);

        String result1 = m.remove("苹果");//10  删除键后返回值
        System.out.println(m);

        Boolean result2 = m.containsKey("梨子");//true


        //Map的遍历方式：
        //1.键找值
        Map<String,String> map = new HashMap<>();
        map.put("大头儿子","小头爸爸");
        map.put("胡英俊","张美丽");
        map.put("刘大耳","张大胆");

        //获取所有的键，放在一个单列集合中
        Set<String> keys = map.keySet();
        for (String key : keys){
            //利用Map集合中的键获取对应的值，get()方法返回对应的值
            String value = map.get(key);
            System.out.println(key + "=" + value);
        }

        //2.键值对
        //获取所有的键值对对象，放在一个单列集合中
        Set<Map.Entry<String, String>> entries = map.entrySet();
        //遍历得到所有键值对
        for (Map.Entry<String, String> entry : entries) {
            String key = entry.getKey();
            String value = entry.getValue();
            System.out.println(key + "=" + value);
        }

        //3.Lambda表达式
        map.forEach((key, value) ->
                System.out.println(key + "=" + value));
    }
}

