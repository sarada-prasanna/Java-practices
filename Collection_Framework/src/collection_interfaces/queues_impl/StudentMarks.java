package collection_interfaces.queues_impl;

public class StudentMarks implements Comparable<StudentMarks>{
	private int maths;
	private int physics;
	@Override
	public String toString() {
		return "StudentMarks [maths=" + maths + ", physics=" + physics + "]";
	}
	public int getMaths() {
		return maths;
	}
	public void setMaths(int maths) {
		this.maths = maths;
	}
	public int getPhysics() {
		return physics;
	}
	public void setPhysics(int physics) {
		this.physics = physics;
	}
	public StudentMarks(int maths, int physics) {
		super();
		this.maths = maths;
		this.physics = physics;
	}
	@Override
	public int compareTo(StudentMarks o) {
		return o.physics - this.physics;
	}
	

}
