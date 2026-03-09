package com.itheima.Method;

//回合制对打
import java.util.Random;
public class test3 {
    public static void main(String[] args) {
        Role r1 = new Role("小A",100);
        Role r2 = new Role("小B",100);

        while (true){
            r1.attack(r2);
            if (r2.getBlood() == 0) {
                System.out.println("小A KO 了小B");
                break;
            }
            r2.attack(r1);
            if (r2.getBlood() == 0) {
                System.out.println("小B KO 了小A");
                break;
            }
        }
    }
}

class Role {
    private String name;
    private int blood;

    public Role() {         //保留空参构造
    }

    public Role(String name, int blood) {
        this.name = name;
        this.blood = blood;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getBlood() {
        return blood;
    }

    public void setBlood(int blood) {
        this.blood = blood;
    }

    public String toString() {
        return "Role{name = " + name + ", blood = " + blood + "}";
    }

    public void attack(Role role){
        Random a = new Random();
        int hurt = a.nextInt(20) + 1;//范围1 <= hurt <= 20
        int remainBlood = role.getBlood() - hurt;
        remainBlood = remainBlood < 0 ? 0 : remainBlood;
        role.setBlood(remainBlood);

        System.out.println(this.getName() + "攻击了" + role.getName() + "造成了" + hurt + "点伤害，" +
                role.getName() + "还剩下" + remainBlood + "点血量");

    }
}
