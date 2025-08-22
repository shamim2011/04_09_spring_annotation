package Com.spring._09;

import org.springframework.context.support.ClassPathXmlApplicationContext;


class App {
    public static void main( String[] args )
    {
    	// Instructing spring framwork to start its activity
    	ClassPathXmlApplicationContext ctx=new ClassPathXmlApplicationContext("spring.cfg.xml");
    	
    	University unobj=(University)ctx.getBean("univ");
    	System.out.println(unobj);
    }
}
