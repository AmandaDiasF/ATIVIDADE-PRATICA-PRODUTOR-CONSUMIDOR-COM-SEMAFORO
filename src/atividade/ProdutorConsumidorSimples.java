package atividade;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Random;
import java.util.concurrent.Semaphore;

public class ProdutorConsumidorSimples {

    private static final int TAMANHO_BUFFER = 5;
    private static Queue<Integer> buffer = new LinkedList<>();
    private static Semaphore semaforo = new Semaphore(1);
    private static Random random = new Random();

    static class Produtor extends Thread {
        @Override
        public void run() {
            while (true) {
                int item = random.nextInt(100);

                try {
                    semaforo.acquire();

                    if (buffer.size() < TAMANHO_BUFFER) {
                        buffer.add(item);
                        System.out.println("Produziu: " + item + " | Buffer: " + buffer);
                    } else {
                        System.out.println("Buffer cheio. Não produziu.");
                    }

                } catch (InterruptedException e) {
                    e.printStackTrace();
                } finally {
                    semaforo.release();
                }

                try {
                    Thread.sleep(2000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    static class Consumidor extends Thread {
        @Override
        public void run() {
            while (true) {
                try {
                    semaforo.acquire();

                    if (!buffer.isEmpty()) {
                        int item = buffer.remove();
                        System.out.println("Consumiu: " + item + " | Buffer: " + buffer);
                    } else {
                        System.out.println("Buffer vazio. Nada para consumir.");
                    }

                } catch (InterruptedException e) {
                    e.printStackTrace();
                } finally {
                    semaforo.release();
                }

                try {
                    Thread.sleep(1500);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    public static void main(String[] args) {
        Produtor produtor = new Produtor();
        Consumidor consumidor = new Consumidor();

        produtor.start();
        consumidor.start();
    }
}