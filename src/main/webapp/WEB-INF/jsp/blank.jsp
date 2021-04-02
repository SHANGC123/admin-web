<%@ page language="java" import="java.util.*" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta http-equiv="X-UA-Compatible" content="IE=edge,chrome=1">
    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <meta name="description" content="">
    <meta name="author" content="Mosaddek">
    <meta name="keyword" content="FlatLab, Dashboard, Bootstrap, Admin, Template, Theme, Responsive, Fluid, Retina">
    <link rel="shortcut icon" href="${pageContext.request.contextPath}/statics/img/favicon.html">

    <title>鼎冠家</title>

    <!-- Bootstrap core CSS -->
    <link href="${pageContext.request.contextPath}/statics/css/bootstrap.min.css" rel="stylesheet">
    <link href="${pageContext.request.contextPath}/statics/css/bootstrap-reset.css" rel="stylesheet">
    <link href="${pageContext.request.contextPath}/statics/css/bootstrap-table.min.css" rel="stylesheet">
    <!--external css-->
    <link href="${pageContext.request.contextPath}/statics/assets/font-awesome/css/font-awesome.css" rel="stylesheet"/>
    <!-- Custom styles for this template -->
    <link href="${pageContext.request.contextPath}/statics/css/style.css" rel="stylesheet">
    <link href="${pageContext.request.contextPath}/statics/css/style-responsive.css" rel="stylesheet"/>
    <link href="${pageContext.request.contextPath}/statics/js/My97DatePicker/skin/WdatePicker.css" rel="stylesheet"/>
    <link href="${pageContext.request.contextPath}/statics/css/selfstyle.css" rel="stylesheet"/>

    <!-- HTML5 shim and Respond.js IE8 support of HTML5 tooltipss and media queries -->
    <!--[if lt IE 9]>
    <script src="${pageContext.request.contextPath}/statics/js/html5shiv.js"></script>
    <script src="${pageContext.request.contextPath}/statics/js/respond.min.js"></script>
    <![endif]-->
</head>

<body>

<section id="container" class="">
    <!--header start-->
    <%--<jsp:include page="common/header.jsp"/>--%>
    <header class="header white-bg pd0">
        <!--logo start-->
        <a href="javascript:initSystemMenu('m14');" class="logo selflogo" >
            <img alt="" src="${pageContext.request.contextPath}/statics/img/login/logo.png">
            <span>鼎冠家后台管理系统</span>
        </a>
        <!--logo end-->

        <div class="top-nav clearfix selftop-nav">
            <ul class="nav pull-right top-menu">
                <!--  <li>
                     <input type="text" class="form-control search" placeholder="Search">
                 </li> -->
                <!-- user login dropdown start-->
                <li class="dropdown">
                    <a data-toggle="dropdown" class="dropdown-toggle bdnone" href="#">
                        <img class="img-circle" alt="" src="${pageContext.request.contextPath}/statics/img/avatar1_small.jpg">
                        <span class="username" id="managerName"></span>
                        <b class="caret"></b>
                    </a>
                    <ul class="dropdown-menu">
                        <div class="log-arrow-up"></div>
                        <li><a href="javascript:initSystemMenu('m13','m17','m72');"><i class="icon-cog"></i>账号设置</a></li>
                        <li><a href="${pageContext.request.contextPath}/login/logout"><i class="icon-key"></i>退出登录</a></li>
                    </ul>
                </li>
                <!-- user login dropdown end -->
<!--                 <li class="dropdown">
                    <a data-toggle="dropdown" class="dropdown-toggle bdnone" href="#">
                        <i class="icon-bell-alt"></i>
                        <span class="username">消息</span>
                    </a>
                    <ul class="dropdown-menu" id=mes>
                    <div class="log-arrow-up" id="mes">
                    </div>
                    
                    </ul>
                </li> -->
            </ul>
        </div>
        <div class="clearfix selfheaderbg colorWhite posr">
            <div class="sidebar-toggle-box sidebar-toggle-box-self mt0">
                <div data-original-title="主菜单" data-placement="right" class="icon-reorder" onclick="clickR()"></div>
            </div>
            <ul class="selfheadernav" id="topMenu">
            </ul>
        </div>
    </header>
    <!--header end-->
    <!--sidebar start-->
    <aside>
        <div id="sidebar" class="nav-collapse ">
            <!-- sidebar menu start-->
            <ul class="sidebar-menu selfmt" id="menuList">

            </ul>
            <!-- sidebar menu end-->
        </div>
    </aside>
    <!--sidebar end-->
    <!--main content start-->
    <section id="main-content">
        <section class="wrapper selfmt" id="mainData">
        </section>
    </section>
    <!--main content end-->
</section>

<!-- 模态框（Modal） -->
<div class="modal fade" id="wgComModal" tabindex="-1" role="dialog" aria-labelledby="myModalLabel"  aria-hidden="true">
    <div class="modal-dialog">
        <div class="modal-content">
            <div class="modal-header">
                <button type="button" class="close" data-dismiss="modal" aria-hidden="true">×</button>
                <h4 class="modal-title" id="wgComModalLabel">动态替换内容</h4>
            </div>
            <div class="modal-body"  id="wgComMain"> 数据努力的加载中.....  </div>
        </div><!-- /.modal-content -->
    </div><!-- /.modal-dialog -->
</div>
<!-- /.modal -->

<div class="modal fade" id="wgRepairModal" tabindex="-1" role="dialog" aria-labelledby="myModalLabel"  aria-hidden="true">
    <div class="modal-dialog">
        <div class="modal-content lc_modalBox" style="width:1000px;">
            <div class="modal-header">
                <button type="button" class="close" data-dismiss="modal" aria-hidden="true">×</button>
                <h4 class="modal-title" id="wgComModalLabel">报修详情</h4>
            </div>
            <div class="modal-body"  id="wgRepairDetail"> 数据努力的加载中.....
            </div>
        </div><!-- /.modal-content -->
    </div><!-- /.modal-dialog -->
</div>
<!-- /.modal -->

<!-- 模态框（Modal） -->
<div class="modal fade" id="wgRepairSendModal" tabindex="-1" role="dialog" aria-labelledby="myModalLabel"  aria-hidden="true">
    <div class="modal-dialog">
        <div class="modal-content">
            <div class="modal-header">
                <button type="button" class="close" data-dismiss="modal" aria-hidden="true" onclick="alertMes()">×</button>
                <h4 class="modal-title" id="wgComModalLabel">处理方式</h4>
            </div>
            <div class="modal-body"  id="wgRepairSendMain"> 数据努力的加载中.....  </div>
        </div><!-- /.modal-content -->
    </div><!-- /.modal-dialog -->
</div>

<!-- 二维码电动卡业务 -->
<div class="modal fade" id="electricCardBuy" tabindex="-1" role="dialog" aria-labelledby="myModalLabel"  aria-hidden="true">
    <div class="modal-dialog">
        <div class="modal-content">
            <div class="modal-header">
                <button type="button" class="close" data-dismiss="modal" aria-hidden="true" onclick="doQuery()">×</button>
                <h4 class="modal-title" id="electricCardBuyQRCodeLable">动态替换内容</h4>
            </div>
            <div class="modal-body"  id="QRCodeMain"> 数据努力的加载中.....  </div>
        </div><!-- /.modal-content -->
    </div><!-- /.modal-dialog -->
</div>

<!-- common js -->
<%@include file="common/jssource.jsp" %>
<%--<%@include file="common/gototop.jsp" %>--%>
<script>
    var menuId = "";
    var userId = "";
    var currentMenu= "";
    var indexMenu = "";
    //定义全局参数，用于控制抽奖活动
    var lotteryId = "";

    //初始化左侧菜单 目录 初始化菜单
    $(document).ready(function () {
        goMainIndex();
        initTopMenu();
        //加载个人信息
        getUserInfo();
    });

    function initTopMenu() {
        $.post("${pageContext.request.contextPath}/system/menuList",{parentId: '0',pageUrl:'common/topMenu'}, function (data) {
            $("#topMenu").empty().append(data);
            currentMenu = indexMenu;
            initSystemMenu(currentMenu);
        });
    }

    function initSystemMenu(parentId,secondId,thirdId) {
        if(indexMenu == parentId){
            commonMenuSend('/sysMain/goMainIndex');
        }
        $.post("${pageContext.request.contextPath}/system/menuList",{parentId: parentId,pageUrl:'common/menuList'},
            function (data) {
                currentMenu = parentId;
                //首页特殊处理
                if(indexMenu === parentId){
                    hideSiderBar();
                }else {
                    displaySiderBar();
                }
                //初始化菜单的链接
                $('.selected').removeClass('selected');
                $('#top_'+parentId).addClass('selected');
                $("#menuList").empty().append(data);
                initSystemMenuSub(0,secondId,thirdId);
            });
    }

    //获取头部用户信息
    function getUserInfo(){
        $.post("${pageContext.request.contextPath}/sysMain/getUserInfo",
            function(data){
                $("#managerName").empty().append(data.managerName);
                indexMenu = data.indexMenu;
            });
    }

    //跳转首页
    function goMainIndex(){
        $.post("${pageContext.request.contextPath}/sysMain/goMainIndex",
            function(data){
                $("#mainData").empty().append(data);
            });
    };

    //隐藏 显示siderbar
    function clickR(){
        if(currentMenu === indexMenu){
            return;
        }
        if ($('#sidebar > ul').is(":visible") === true) {
            hideSiderBar();
        } else {
            displaySiderBar();
        }
    }

    function displaySiderBar(){
        $('#main-content').css({
            'margin-left': '180px'
        });
        $('#sidebar > ul').show();
        $('#sidebar').css({
            'margin-left': '0'
        });
        $("#container").removeClass("sidebar-closed");
    }

    function hideSiderBar() {
        $('#main-content').css({
            'margin-left': '0px'
        });
        $('#sidebar').css({
            'margin-left': '-180px'
        });
        $('#sidebar > ul').hide();
        $("#container").addClass("sidebar-closed");
    }
    //消息
/*     $(document).ready(function(){
    	$.post("${pageContext.request.contextPath}/sysMain/goMes",
    	function(data){
    		   var obj=data;
    	       var tbody="";
    		   $.each(obj,function(n,value) { 
    	       var trs = "";
    	       var da=getMyDate(value.time);
    	       //'m1','m2','m6'
    	       	      //<a href="javascript:void(0);" onclick="initSystemMenu('m1','m2','m6');"><span>${status.index + 1}.</span>手机${user}注册业主，信息冲突 </a></p>
    	             //trs += " <li><a href="+"${pageContext.request.contextPath}"+value.id+"><span> " +value.time+" </span>" + value.type +"</a></li>";  
    	             trs += '<li><a href="javascript:void(0);" onclick="initSystemMenu('+value.id+');"><span>'+da+'</span>'+value.type+'</a></li>';
    	             tbody += trs;         
    	           });  
    	         $("#mes").append(tbody);  
    	});
    });  */

</script>
<script src="${pageContext.request.contextPath}/statics/js/ask.js"></script>
</body>
</html>
