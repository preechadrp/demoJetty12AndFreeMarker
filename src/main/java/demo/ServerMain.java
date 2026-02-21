package demo;

import java.util.concurrent.Executors;

import org.eclipse.jetty.ee10.servlet.ServletContextHandler;
import org.eclipse.jetty.server.Server;
import org.eclipse.jetty.server.ServerConnector;
import org.eclipse.jetty.util.component.LifeCycle;
import org.eclipse.jetty.util.thread.VirtualThreadPool;

public class ServerMain {
    public static void main(String[] args) throws Exception {
    	//รองรับ virtual thread
    	var threadPool = new VirtualThreadPool();
    	threadPool.setVirtualThreadsExecutor(Executors.newThreadPerTaskExecutor(Thread.ofVirtual().name("jetty-vt-", 0).factory()));

        Server server = new Server(threadPool);

        ServerConnector httpConnector = new ServerConnector(server);
        httpConnector.setPort(8080);
        server.addConnector(httpConnector);

        ServletContextHandler context = new ServletContextHandler(ServletContextHandler.SESSIONS);
        context.setContextPath("/");

        // register servlet
        context.addServlet(demo.HelloServlet.class, "/hello.dx");

        server.setHandler(context);

        server.setStopTimeout(60000);
		server.setStopAtShutdown(true);
		server.addEventListener(new LifeCycle.Listener() {
			@Override
			public void lifeCycleStopping(LifeCycle event) {
				System.out.println("Jetty is stopping gracefully");
			}
			@Override
			public void lifeCycleStopped(LifeCycle event) {
				System.out.println("Jetty fully stopped");
			}
		});
        server.start();
        System.out.println("test url = http://localhost:8080/hello.dx");
        server.join();
    }
}
