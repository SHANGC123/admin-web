<%@ page language="java" import="java.util.*" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core"  prefix="c"  %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<c:if test="${fn:length(menuList)>=1}">
    <c:forEach items="${menuList}" var="item" varStatus="status">
        <li class="sub-menu hightOpen" id="${item.menuId}" onclick="outActive('${item.menuId}')">
            <c:choose>
                <c:when test="${item.subNum>=1}">
                    <a href="javascript:;" class="">
                        <i class="${item.icon}"></i>
                        <span>${item.name}</span>
                        <span class="arrow"></span>
                    </a>
                    <ul class="sub" id="menu_sub_${item.menuId}">
                        <c:if test="${!status.last}">
                            <script type="text/javascript">menuId = menuId+'${item.menuId}'+
                            ',';</script>
                        </c:if>
                        <c:if test="${status.last}">
                            <script type="text/javascript"> menuId = menuId +'${item.menuId}';</script>
                        </c:if>
                    </ul>
                </c:when>
                <c:otherwise>
                    <a href="javascript:void(0);" id="a_${item.menuId}" class="" onclick="commonMenuSend('${item.url eq null ? "/usr/hello":item.url}')">
                        <i class="${item.icon}"></i>
                        <span>${item.name}</span>
                    </a>
                </c:otherwise>
            </c:choose>
        </li>
    </c:forEach>
</c:if>
   <script type="text/javascript">
    //初始化左侧菜单
    function initSystemMenuSub(i,secondId,thirdId) {
        var temp = menuId.split(',');
        if (temp.length >= (i + 1)) {
            $.post("${pageContext.request.contextPath}/system/menuList", {parentId: temp[i],pageUrl:'common/menuSub'},
                function (data) {
                    $("#menu_sub_" + temp[i]).empty().append(data);
                    initSystemMenuSub(i + 1,secondId,thirdId);//防止线程并非，采用递归函数
                });
        }else{

            //判断是否指定了跳转地址
            if(typeof secondId ==='string' && secondId.length >0){
                $('#'+secondId).click();
                $('#'+thirdId).find('a').first().click();
//                $('#a_'+secondId).click();
//                $('#a_'+thirdId).click();
            }else {
                var wSize = $(window).width();
                if (wSize > 768) {
                    var $first = $('.sub-menu').first();
                    $first.find('a').first().click();
                    $first.find('.sub').find('.menuSub').first().find('a').click();
                }
            }
            menuId = "";
        }
    }
    function outActive(menuId, event) {
        $(".hightOpen").removeClass("active");
        $("#" + menuId).addClass("active");
    }
    function insideActive(menuId, event) {
        $(".menuSub").removeClass("active");
        $("#" + menuId).addClass("active");
    }
   </script>
<!--common script for all pages-->
<script src="${pageContext.request.contextPath}/statics/js/common-scripts.js"></script>