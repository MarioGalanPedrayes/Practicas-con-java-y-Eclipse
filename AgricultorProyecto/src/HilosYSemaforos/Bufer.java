package HilosYSemaforos;

import java.util.concurrent.Semaphore;

public interface Bufer {

	boolean finalizar = false;
	void producirMelones(Semaphore melones);
	void producirPepinos(Semaphore pepinos);
	void consumirPepinos(Semaphore pepinos);
	void consumirMelones(Semaphore melones);
	void acabarIteraciones();
	boolean fin();
}
