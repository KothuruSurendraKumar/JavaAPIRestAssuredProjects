package JSONDemo;

//import org.json.JSONObject;

public class JsonFile {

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

//		for (int i = 0; i < count; i++) {
//			JSONObject obj = new JSONObject();
//			obj.put("name", name);
//			obj.put("dataCenter", dataCenter);
//			obj.put("pod", pod);
//			obj.put("appServerGroupName", appServerGroupName);
//			obj.put("ipAddress", ipAddress);
//			obj.put("port", startPort + i);
//			obj.put("enabled", enabled);
//			obj.put("useFQDN", useFQDN);
//
//			System.out.println(obj.toString(2) + ","); // pretty-print with comma
//		}
	}

}
