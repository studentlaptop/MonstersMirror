package io.studentlaptop.monsters.monster.stats;

public interface Stat {
    int getHealth();

    void setHealth(int health);

    int getAttack();

    void setAttack(int attack);

    int getDefense();

    void setDefense(int defense);

    int getSpecialAttack();

    void setSpecialAttack(int specialAttack);

    int getSpecialDefense();

    void setSpecialDefense(int specialDefense);

    int getSpeed();

    void setSpeed(int speed);
}
