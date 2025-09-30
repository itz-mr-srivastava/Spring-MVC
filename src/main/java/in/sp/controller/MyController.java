package in.sp.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import in.sp.beans.User;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;

@Controller
public class MyController {
	
	@GetMapping("/hellopage")
	public ModelAndView modelAndView() {
		ModelAndView modelAndView = new ModelAndView();
		System.out.println("Hello from Controller");
		modelAndView.setViewName("hello");
		return modelAndView;
	}
	
	@GetMapping("/formpage")
	public String formpageString() {
		return "form";
	}
	
//  the traditional servlet way, that is not much uses now	
//	@PostMapping("/submitform")
//	public ModelAndView handleForm(HttpServletRequest request) {
//		ModelAndView modelAndView = new ModelAndView();
//		modelAndView.setViewName("profile");
//		String nameString = request.getParameter("name1");
//		String emaiString = request.getParameter("email1");
//		String phonenoString = request.getParameter("phone");
//		
//		System.out.println("" + nameString+ " " + emaiString + " "+ phonenoString);
//		return modelAndView;
//	}
	
//  used in spring when manually get the data from the form and when the attributes names in the form and variable names in the model are different	
//	@PostMapping("/submitform")
//	public ModelAndView handleForm(
//			@RequestParam("name1") String nameString,
//			@RequestParam("email1") String emaiString,
//			@RequestParam("phone") String phonenoString,
//			Model model
//			) {
//		ModelAndView modelAndView = new ModelAndView();
//		modelAndView.setViewName("profile");
//		
//		User user = new User();
//		user.setName1(nameString);
//		user.setEmail1(emaiString);
//		user.setPhone(phonenoString);
//		
////		model.addAttribute("model_name", nameString);
////		model.addAttribute("model_email", emaiString);
////		model.addAttribute("model_phone", phonenoString);
//		
//		model.addAttribute("model_user", user);
//		
//		System.out.println("" + nameString+ " " + emaiString + " "+ phonenoString);
//		return modelAndView;
//	}
	
	// modern way
	@PostMapping("/submitform")
	public ModelAndView handleForm(@ModelAttribute User user) {
		ModelAndView modelAndView = new ModelAndView();
		modelAndView.setViewName("profile");
		
		return modelAndView;
		
	}
	

}
