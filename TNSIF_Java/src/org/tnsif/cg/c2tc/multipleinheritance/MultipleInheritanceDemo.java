package org.tnsif.cg.c2tc.multipleinheritance;

interface Camera
{
	void takePhoto();
}

interface MusicPlayer
{
	void playMusic();
}

class SmartPhone implements Camera, MusicPlayer      // one class, two interfaces
{  
	@Override
	public void takePhoto()
	{
		System.out.println("Photo taken");
	}

	@Override
	public void playMusic()
	{
		System.out.println("Music playing");
	}
}

public class MultipleInheritanceDemo {

	public static void main(String[] args) {

		SmartPhone phone = new SmartPhone();
		phone.takePhoto();
		phone.playMusic();
	}

}