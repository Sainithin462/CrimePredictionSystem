
package com.sainithin;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class PredictServlet extends HttpServlet{

	public void service(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException
	{
		
		String state=req.getParameter("state");
		String crimetype=req.getParameter("crimetype");
		
		int cases=CrimeDAO.getCrimeCount(state,crimetype);
		
		String prediction;
		
		if(cases>=1000)
		{
			prediction="High Crime Rate";
		}
		else if(cases >500 && cases<1000)
		{
			prediction="Medium Crime Rate";
		}
		else
		{
			prediction ="Low Crime Rate";
		}
		
		req.setAttribute("result",cases);
		req.setAttribute("cases", prediction);
		
		RequestDispatcher rd= req.getRequestDispatcher("result.jsp");
		rd.forward(req, res);
	}
}
