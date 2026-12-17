package scene;

import java.awt.Graphics;


public abstract class Scene{


	public static boolean isRunning = false;
	
    public abstract void update();

	public abstract void render(Graphics g);

	public  void gui(Graphics g){};
	
	public abstract void onDestroy();
	

}
