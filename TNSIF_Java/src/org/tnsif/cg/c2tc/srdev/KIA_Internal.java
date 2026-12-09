package org.tnsif.cg.c2tc.srdev;

import org.tnsif.cg.c2tc.jrdev.KIA_AirBags;
import org.tnsif.cg.c2tc.jrdev.KIA_Speedlimit;

public class KIA_Internal {

	public static void main(String[] args) {

		KIA_AirBags air = new KIA_AirBags();
		air.disp_airBag();

		KIA_Speedlimit speed = new KIA_Speedlimit();
		speed.disp_speedLimit();
	}

}