package net.brnbrd.delightful.compat.ars_nouveau;

import net.brnbrd.delightful.compat.Modid;
import net.brnbrd.delightful.compat.collectorsreap.GummyItem;

public class SourceBerryGummyItem extends GummyItem {
	public SourceBerryGummyItem(Properties prop) {
		super(prop);
	}

	@Override
	public Modid[] getModid() {
		return new Modid[]{Modid.AN};
	}
}
