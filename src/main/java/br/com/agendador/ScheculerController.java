package br.com.agendador;

import java.io.IOException;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class AgendadorController
 * Ex.: https://www.digitalocean.com/community/tutorials/threadpoolexecutor-java-thread-pool-example-executorservice
 * Utilizando ThreadPoolExecutor - Indicado para execução manual tomcat 7.0
 *
 *
 * Para execução schedulada, utilizar o ScheduledThreadPoolExecutor disponível a partir da versão 9 do tomcat
 * https://tomcat.apache.org/tomcat-9.0-doc/api/org/apache/tomcat/util/threads/ScheduledThreadPoolExecutor.html
 *	Thread pool lives on
 *	The thread pool of an executor service may continue running after its parent app has ended. This includes web apps.
 *  Ao fazer uso do ScheduledThreadPoolExecutor é necessário matar todas as threads antes de sair
 *	Fazer uso do ServletContextListener -
 *	The pair of methods are contextInitialized and contextDestroyed @Weblistener
 *  https://stackoverflow.com/questions/69211028/scheduledthreadpoolexecutor-doesn-t-terminate-after-the-web-application-is-close
	https://stackoverflow.com/questions/16294937/how-to-destroy-a-scheduled-thread-as-tomcat-shuts-down	

	Exemplo para ScheduledThreadPoolExecutor
	https://www.logicbig.com/how-to/code-snippets/jcode-java-concurrency-scheduledthreadpoolexecutor.html 
	https://www.tabnine.com/code/java/classes/java.util.concurrent.ScheduledThreadPoolExecutor

	Guardando o scheduler no contexto - Busca configuração ServletContextListener web.xml tomcat
	Ex.: https://www.devmedia.com.br/hibernate-na-web/8781
	https://www.digitalocean.com/community/tutorials/servletcontextlistener-servlet-listener-example#servlet-context-listener
	C:\Users\joaovictor\Documents\Alura\ServletListenerExample.zip
*/
@WebServlet("/AgendadorController")
public class ScheculerController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    public ScheculerController() {
        super();
		System.out.println("Criado Scheduller");
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) 
			                                                       throws ServletException, IOException {
		
		ServletContext servletContext = request.getServletContext();
		
		 //RejectedExecutionHandler implementation
        RejectedExecutionHandlerImpl rejectionHandler = new RejectedExecutionHandlerImpl();
        //Get the ThreadFactory implementation to use
        ThreadFactory threadFactory = Executors.defaultThreadFactory();
        //creating the ThreadPoolExecutor
//        ThreadPoolExecutor executorPool = new ThreadPoolExecutor(2, 4, 10, TimeUnit.SECONDS, 
//        		                                             new ArrayBlockingQueue<Runnable>(2), 
//        		                                                     threadFactory, rejectionHandler);
        ScheduledThreadPoolExecutor scheduled = new ScheduledThreadPoolExecutor(2,  threadFactory, rejectionHandler);
        //start the monitoring thread
        MyMonitorThread monitor = new MyMonitorThread(scheduled, 3);
        Thread monitorThread = new Thread(monitor);
        monitorThread.start();
        //submit work to the thread pool
        //for(int i=0; i<10; i++){
//        	scheduled.execute(new WorkerThread("cmd1"));
//        	scheduled.execute(new WorkerThread("cmd2"));
//        	scheduled.execute(new WorkerThread("cmd3"));
        //}
        
        scheduled.scheduleAtFixedRate(new WorkerThread("cmd1"), 0, 3, TimeUnit.SECONDS);
        servletContext.setAttribute("agendador" + 1, scheduled);
        
        try {
			Thread.sleep(20000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        //shut down the pool
        //scheduled.shutdown();
        //shut down the monitor thread
        try {
			Thread.sleep(5000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        monitor.shutdown();
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

}
