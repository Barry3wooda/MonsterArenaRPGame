package game.weapons;
import game.entities.Monster;

public class Sword extends Weapon {
    private int comboCounter;

    public Sword(){
        super("Iron Sword" , 50 , 15);
        this.comboCounter = 0;
    }
    @Override
    public int calculateDamage(Monster target){
        comboCounter++;
        int bonusDamage = comboCounter * 2;
        int totalDamage = getBaseDamage() + bonusDamage;

        if ( comboCounter >= 3) {
            System.out.println(" COMBO x" + comboCounter + "! ");
        }

        if(comboCounter > 3){
            comboCounter = 3;
        }

        return totalDamage;
    }
        public void resetCombo(){
        if(comboCounter > 0) {
            System.out.println("💨 Combo reset!");
            comboCounter = 0 ;
        }
    }
        public int getComboCounter(){
            return comboCounter;
        }
    }

