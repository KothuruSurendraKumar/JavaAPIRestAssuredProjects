package com;

import java.util.LinkedHashMap;
import java.util.Map;

import org.json.JSONObject;

public class JSONFIle {

	public static void main(String[] args) {
		String name = "vm-17-182-73-3.us-west-2.compute.is.apple.com";
		String dataCenter = "MAIDEN";
		String pod = "ALL";
		String appServerGroupName = "default";
		String ipAddress = "17.182.73.3";
		boolean enabled = true;
		boolean useFQDN = true;

		int startPort = 8000; // starting port
		int count = 64; // total number of entries

		for (int i = 0; i < 64; i++) {
			int port = 8000 + i;

			Map<String, Object> orderedMap = new LinkedHashMap<>();
			orderedMap.put("name", name);
			orderedMap.put("dataCenter", dataCenter);
			orderedMap.put("pod", pod);
			orderedMap.put("appServerGroupName", appServerGroupName);
			orderedMap.put("ipAddress", ipAddress);
			orderedMap.put("port", port);
			orderedMap.put("enabled", true);
			orderedMap.put("useFQDN", true);

			JSONObject json = new JSONObject(orderedMap);
			System.out.println(json.toString(2));
		}
	}

}
