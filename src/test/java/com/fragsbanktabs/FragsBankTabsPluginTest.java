package com.fragsbanktabs;

import net.runelite.client.RuneLite;
import net.runelite.client.externalplugins.ExternalPluginManager;

public class FragsBankTabsPluginTest
{
	public static void main(String[] args) throws Exception
	{
		ExternalPluginManager.loadBuiltin(FragsBankTabsPlugin.class);
		RuneLite.main(args);
	}
}
