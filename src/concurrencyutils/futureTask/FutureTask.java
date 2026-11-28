package concurrencyutils.futureTask;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

public class FutureTask
{
	static void main() throws InterruptedException
	{
		ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(4);

		ScheduledFuture<?> task = scheduler.scheduleAtFixedRate(() -> IO.println("Hello")
		, 0, 5, TimeUnit.SECONDS);

		ScheduledFuture<?> task2 = scheduler.scheduleAtFixedRate(() -> IO.println("World")
				, 1, 5, TimeUnit.SECONDS);

		TimeUnit.SECONDS.sleep(10L);
		task.cancel(true);
		task2.cancel(true);

		scheduler.shutdown();

		IO.println("Executed task.");
	}
}
