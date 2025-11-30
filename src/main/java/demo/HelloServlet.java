package demo;

import jakarta.servlet.http.*;
import jakarta.servlet.ServletException;
import java.io.*;
import java.util.*;

import freemarker.template.*;

public class HelloServlet extends HttpServlet {

	private static final long serialVersionUID = -8339767492006103422L;

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp)
			throws ServletException, IOException {

		try {
			resp.setContentType("text/html; charset=UTF-8");

			Map<String, Object> datas = new HashMap<>();
			datas.put("message", "Hello FreeMarker + Jetty 12! นายธีภพ,นายปวิช");

			//สร้าง list เช่นชื่อสินค้า
			List<String> items = Arrays.asList("Apple", "Banana", "Orange");
			datas.put("items", items);

			//ใช้ข้อมูลเป็น Object แทน String ก็ได้
			List<Product> list = new ArrayList<>();
			list.add(new Product("Keyboard", 500));
			list.add(new Product("Mouse", 300));
			list.add(new Product("Monitor", 3500));
			datas.put("products", list);

			Template template = FreeMarkerConfig.getCfg().getTemplate("hello.ftl");
			template.process(datas, resp.getWriter());
		} catch (TemplateException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}

	}
}
