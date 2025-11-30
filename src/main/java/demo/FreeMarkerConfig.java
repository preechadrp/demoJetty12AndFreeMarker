package demo;

import freemarker.template.Configuration;

public class FreeMarkerConfig {

	private static final Configuration cfg = new Configuration(Configuration.VERSION_2_3_34);

	static {
		try {
			cfg.setClassLoaderForTemplateLoading(HelloServlet.class.getClassLoader(), "templates");
			cfg.setDefaultEncoding("UTF-8");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public static Configuration getCfg() {
		return cfg;
	}

}
