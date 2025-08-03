package but_univ_lille.sae302.model.computing;

public class Point {
	private Object x;
	private Object y;
	private Object subject;
	
	public Point(Object x, Object y, Object subject) {
		this.x = x;
		this.y = y;
		this.subject = subject;
	}

	public Object getX() {
		return x;
	}

	public Object getY() {
		return y;
	}
	
	public Object getSubject() {
		return subject;
	}

	public void setX(Object x) {
		this.x = x;
	}

	public void setY(Object y) {
		this.y = y;
	}
	
	public void setSubject(Object subject) {
		this.subject = subject;
	}
	
	public String toString() {
		return "Point: [x="+this.getX()+";y="+this.getY()+";subject="+this.getSubject()+"]";
	}
	
}
