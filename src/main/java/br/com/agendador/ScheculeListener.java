package br.com.agendador;

import java.util.concurrent.ScheduledThreadPoolExecutor;

import javax.servlet.ServletContext;
import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import javax.servlet.annotation.WebListener;

/**
 * Application Lifecycle Listener implementation class ScheculeListener
 *
 */
//@WebListener
public class ScheculeListener implements ServletContextListener {
	
	private ScheduledThreadPoolExecutor scheduled;

    /**
     * Default constructor. 
     */
    public ScheculeListener() {
		System.out.println("Criado ScheculeListener");
    }

	/**
     * @see ServletContextListener#contextDestroyed(ServletContextEvent)
     */
    public void contextDestroyed(ServletContextEvent sce)  { 
    	ServletContext servletContext = sce.getServletContext();
    	scheduled = (ScheduledThreadPoolExecutor) servletContext.getAttribute("agendador1");
    	System.out.println("Agendador Destruido!" + scheduled );
    }

	/**
     * @see ServletContextListener#contextInitialized(ServletContextEvent)
     */
    public void contextInitialized(ServletContextEvent sce)  { 
    	ServletContext servletContext = sce.getServletContext();
    	scheduled = (ScheduledThreadPoolExecutor) servletContext.getAttribute("agendador1");
    	System.out.println("Agendador instanciado!" + scheduled );
    }
	
}
