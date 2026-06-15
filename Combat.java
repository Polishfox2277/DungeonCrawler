class Combat {
    private int turn;
    public Combat(int turn){
        this.turn = turn;
    }

    public int getTurn(){
        return this.turn;
    }
    public void nextTurn(){
        this.turn +=1;
    }

    public void playerMeleeAttack(Player player, Enemy enemy){
        
        if(enemy.isAlive() == false){
            System.out.println(enemy.getName() +" has fallen, combat lasted "+getTurn());
        }
        else{
            System.out.println(player.getName()+"Is attacking "+enemy.getName()+"for "+player.getWeapon().getDamage());
            enemy.takeDamage(player.getWeapon().getDamage());
            System.out.println("player hp: "+player.getHP()+" | enemy hp:"+enemy.getHP());
            nextTurn();
        }
    }

    public void enemyMeleeAttack(Player player, Enemy enemy){

        if(player.isAlive() == false){
            System.out.println(player.getName() +" has fallen, combat lasted "+getTurn()+" GAME OVER");
        }
        else{
            System.out.println(enemy.getName()+"Is attacking "+player.getName()+"for "+enemy.getWeapon().getDamage());
            player.takeDamage(enemy.getWeapon().getDamage());
            nextTurn();
        }
    }
}
