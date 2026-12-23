package org.tnsif.cg.c2tc.lambdaexp;

@FunctionalInterface
interface Drawable
{
	public void draw();
}
class Test implements Drawable
{
    int width=10;
	@Override
	public void draw() {
		
		System.out.println("Drawing a width "+width);
	}
}
public class WithOutLambdaExpDemo {

	public static void main(String[] args) {
		
			Test test=new Test();
			test.draw();

	}

}