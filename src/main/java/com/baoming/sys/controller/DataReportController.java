package com.baoming.sys.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping(value="/data")
public class DataReportController {
	

	@RequestMapping(value="/dataIndex")
	public String dataIndex(@RequestParam Map<String,Object> param,Model model){
		model.addAttribute("startDate", param.get("startDate"));
		model.addAttribute("endDate", param.get("endDate"));
		model.addAttribute("comId", param.get("comId"));
		return "dataReport/dataReportIndex";
	}

}
