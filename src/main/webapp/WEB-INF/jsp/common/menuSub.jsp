<%@ page language="java" import="java.util.*" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core"  prefix="c"  %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>  
  <c:if test="${fn:length(menuList)>=1}">
   <c:forEach  items="${menuList}"  var="item">
     <li class="menuSub" id="${item.menuId}" onclick="insideActive('${item.menuId}')"><a class="${item.icon}" id="a_${item.menuId}" href="javascript:void(0);" onclick="commonMenuSend('${item.url eq null ? "/usr/hello":item.url}')">${item.name}</a></li>
   </c:forEach>
  </c:if>
   