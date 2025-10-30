/*Nuestra empresa de software quiere desarrollar un nuevo videojuego FPS (shooter).
Nuestra labor en esta empresa es encargarnos de las físicas y de las interacciones entre
objetos y nos han encargado que programemos ciertas funcionalidades.
1. getDamage(int speed, int armor, int distance) : return int --> Esta función debe
devolver el daño que ha recibido el personaje. La lógica será la siguiente.
• Si la distancia es inferior o igual a 3 metros se considera disparo cercano
(ignora armor). Damage = (speed/10)
• Si la velocidad de la bala es superior a 500 m/s y la distancia inferior a 20
metros se considera disparo cercano (ignora armor). Damage = (speed/10)
• Si la velocidad de la bala es superior a 500 m/s y la distancia es superior a 20
metros, se aplica la siguiente fórmula ((speed/10) - armor)
• Para todos los demás casos ((speed/10) - armor+(distance/10))
NOTA: Si el damage es negativo, se devuelve 0.
2. isDeadByBodyShot(int life, int damage) : return boolean --> Esta función
simplemente resta el daño recibido a la vida que le queda al personaje. Si al hacer la
resta la vida es 0 o inferior, el personaje muere.
3. getNumObjects(boolean[][] map) : return int --> Esta función se le pasa como
parámetro un mapa de un escenario. Nuestra labor será la de devolver el número de
objetos que se han encontrado en el escenario. El mapa es booleano, esto quiere decir
que si es false en esa parte del mapa se encuentra paisaje sin relevancia, en cambio, si
es true, en esa parte del mapa se encuentra un objeto con el que se puede interactuar.
4. isHit(boolean[][] screen, int y, int x) : return boolean. --> Está función recibe como
parámetros la pantalla del jugador y donde ha disparado (coordenadas). La pantalla
será parecida a la del ejemplo. Tendremos que devolver si el objetivo ha recibido
impacto o no.
5. isHeadShot(boolean[][] screen, int y, int x) : return boolean --> Exactamente igual
que la anterior, pero en este caso debemos saber si la posición en la que dispara es la
columna central de la primera fila del enemigo. En ese caso, el disparo sería en la
cabeza y devolveríamos un true.
6. getEnemyPosition(boolean[][] screen) : return int[] --> Esta función se le pasa como
parámetro la pantalla del jugador cuando está en combate. En cada instante solo
puede haber un enemigo ¿Como saber la posición del enemigo en la pantalla? Los
enemigos siempre ocuparán un espacio de 3x5 de tal manera que se tiene que
devolver el centro de la figura. La función devolverá: Y, X. return del ejemplo: 4, 3
NOTA: Si no existe enemigo en esos momentos, devolverá 0, 0*/


public class Main {
    public static void main(String[] args) {


    }

    public static int getDamage(int speed, int armor, int distance) {
        int damage = 0;
        if (distance < 3) {
            damage = speed / 10;
        } else if (speed > 500 && distance < 20) {
            damage = (speed / 10);
        } else if (speed > 500 && distance > 20) {
            damage = (speed / 10) - armor;
        } else {
            damage = ((speed / 10) - armor - (distance / 10));
        }

        if (damage < 0) {
            return 0;
        } else {
            return damage;
        }
    }

    public static boolean isDeadByBodyShot(int life, int damage) {

        if (life - damage <= 0) {
            return true;

        } else {
            return false;
        }
    }

    public static int getNumObjects(boolean[][] map) {
        int objetos = 0;
        for (int i = 0; i < map.length; i++) {
            for (int j = 0; j < map.length; j++) {
                if (map[i][j] == true) {
                    objetos++;
                }
            }
        }
        return objetos;
    }

    public static boolean isHit(boolean[][] screen, int y, int x) {
        for (int i = 0; i < screen.length; i++) {
            for (int j = 0; j < screen.length; j++) {
                if (screen[i=y][j=x]) {
                    return true;
                } else {
                    return false;
                }
            }
        }
        return false;

    }
        public static boolean isHeadShot ( boolean[][] screen, int y, int x) {
          if(!(x==0 || x== screen.length)&& (y==0 || !screen[y-1][x]) && (screen[y][x] && screen[y][x+1] && screen[y][x-1])){
              return true;
            }else{
              return false;
            }
        }

        public static int[] getEnemyPosition ( boolean[][] screen){
            int[]ombligo= new int[2];
            for (int i = 0; i < screen.length; i++) {
                for (int j = 0; j < screen[0].length; j++) {
                    if (screen[i][j]) {
                        ombligo[0] = i+2;
                        ombligo[1] = j+1;
                        return ombligo;
                    }
                }
            }
            return ombligo;
        }

    }



