package com.example.harjoitustyo;

import android.view.View;
import android.widget.Button;
import android.widget.TextView;

public class BattleField extends Storage{
    public void fight(Lutemon f1, Lutemon f2, TextView battlelog) { /// fighter 1 and fighter 2
        StringBuilder sb = new StringBuilder();
        sb.append(f1.getName() + ", atk: " + f1.attack() + ", def: " + f1.defense() + ", HP: " + f1.getHealth() + "/" + f1.getMaxHealth() + "\n");
        sb.append(f2.getName() + ", atk: " + f2.attack() + ", def: " + f2.defense() + ", HP: " + f2.getHealth() + "/" + f2.getMaxHealth() + "\n");
        sb.append("----------\n");

        while (f1.isAlive() && f2.isAlive()) {
            sb.append(f1.getName() + " attacks " + f2.getName() + "!\n");
            f2.takeDamage(f1);
            if (f2.isAlive()) {
                sb.append(f2.getName() + ": " + f2.getHealth() + "/" + f2.getMaxHealth() + "\n");
                sb.append(f2.getName() + " attacks " + f1.getName() + "!\n");
                f1.takeDamage(f2);
                if (f1.isAlive()) {
                    sb.append(f1.getName() + ": " + f1.getHealth() + "/" + f1.getMaxHealth() + "\n");
                }
            }
        }

        sb.append("----------\n");

        if (f1.isAlive()) {
            sb.append(f1.getName() + " was victorious and " + f2.getName() + " was defeated.\n");
            f1.addVictory();
            f1.addExperience();
        } else {
            sb.append(f2.getName() + " was victorious and " + f1.getName() + " was defeated.\n");
            f2.addVictory();
            f2.addExperience();
        }
        battlelog.setText(sb.toString());
    }

}
