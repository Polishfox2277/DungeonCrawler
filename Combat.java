import java.util.Scanner;

class Combat {
    private int turn;
    public Combat(int turn){
        this.turn = turn;
    }
    public Combat(){

    }

    public int getTurn(){
        return this.turn;
    }
    public void nextTurn(){
        this.turn +=1;
    }

    public void basicCombat(Character player, Character enemy){
        while (true) { 
            if (!(player.isAlive())||!(enemy.isAlive())){
                break;
            }
            else{
            Main.clearConsole();
            System.out.println("PLAYER");
            player.displayInterface();
            System.out.println("\n");
            System.out.println("ENEMY");
            enemy.displayInterface();
            System.out.println("To attack type melee to open inventory type invenvtory");
            Scanner scanner = new Scanner(System.in);
            System.out.print(player.getName() +" Action: ");
            String playerAction = scanner.nextLine();
            playerAction = playerAction.toUpperCase();
            switch (playerAction) {
            case "ATTACK MELEE":
                Attack(player, enemy, "MELEE");
                Attack(enemy, player, "MELEE");
                break;
            default:
                throw new AssertionError();
        }
            }
        }



    }

    public void Attack(Character attacker, Character target, String attackType){
        switch (attackType) {
            case "MELEE":
                double attackValue = attacker.getMeleeDMG();
                Weapon weapon = attacker.getEquipedWeapon();
                if (weapon != null) attackValue += weapon.getDamage();
                
                double armor = 0;
                Armor armorObj = target.getEquipedArmor();
                if (armorObj != null) armor = armorObj.getUniverstalResistance();
                
                double damage = attackValue - armor;
                if (damage > 0) {
                    target.setHP(target.getHP() - damage);
                } else {
                    System.out.println("Atak zbyt słaby! Nic nie robi.");
                }
                break;
            case "RANGED":
                break;
            case "MAGIC":
                break;
            default:
                throw new AssertionError();
        }
    }

}
