<%@ page language="java" import="java.util.*" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core"  prefix="c"  %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<c:forEach items="${menuList}" var="item">
    <li class=""><a href="javascript:void(0)" class="top-menu" onclick="initSystemMenu('${item.menuId}');" id="top_${item.menuId}">${item.name}</a></li>
</c:forEach>
   