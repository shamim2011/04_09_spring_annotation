package Com.spring._09;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;


public class University {
//	@Autowired     // Acting like ****(byType)***  
//	@Qualifier("prof2")
	Professor profesr;

	public University() {
		super();
		// TODO Auto-generated constructor stub
	}
	@Autowired
	public University(Professor profesr) {
		super();
		System.out.println("Constructor got execute");  // Only for constructor
		this.profesr = profesr;
	}

	public Professor getProfesr() {
		return profesr;
	}

	public void setProfesr(Professor profesr) {
		System.out.println("Setter got execute");   // Only for setter in (byName/byType)
		this.profesr = profesr;
	}

	@Override
	public String toString() {
		return "University [profesr=" + profesr + "]";
	}
}
