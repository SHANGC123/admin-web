<%@ page language="java" import="java.util.*" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html  lang="zh_CN">
  <head>
    <title>鼎冠家后台管理平台</title>
    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <meta http-equiv="X-UA-Compatible" content="IE=9">
    <link rel="shortcut icon" href="${pageContext.request.contextPath}/statics/img/favicon.ico">
        <!-- 引用全局的样式 -->
        <%@include file="common/csssource.jsp" %>
  </head>
  <body> 
  	<!--背景遮布-->
		<div class="lc_version"></div>
		<div class="lc_ss">
				<div class="lc_circle">
				<img src="${pageContext.request.contextPath}/statics/img/falses.png" class="lc_false"/>
				</div><br />
				<strong class="lc_ssTop">鼎冠家员工端APP</strong><br />
				<span id="phoneUp">手机下载</span>
				<span id="pcUp">电脑下载</span>
				<img src="${pageContext.request.contextPath}/statics/img/downloadnew3.png" class="lc_ewm"/>
				<div class="lc_phone">
					<div class="lc_android">
						<a   id="Aapp"><i class="icon-android lc_phones"></i>
						<span>Android版下载</span></a>
					</div><br />
					<div class="lc_ios">
						 <a  id="ios" target="_blank"><i class="icon-apple lc_phones"></i> 
						 <span>iOS版本下载</span></a>
					</div>
				</div>
		</div>
		
  		
   <section id="container" class="">
      <!--header start-->
      <!--header end-->
      <!--sidebar start-->
      <aside>
           <div id="sidebar"  class="nav-collapse">
            <!-- sidebar menu start-->
            <ul class="sidebar-menu" id="menuMain">
           
           
            </ul>
              <!-- sidebar menu end-->
        </div>
      </aside>
      <!--sidebar end-->
      <!--main content start-->
      <section id="main-content">
          <section class="wrapper"  id="mainData">              
          </section>          
                  <footer class="main-footer">
    					<div class="pull-right hidden-xs lc_footerRight">
      						Version 1.0
    					</div>
    					Copyright &copy; 2019 <a href="" target="_blank"></a> All Rights Reserved
  				</footer>
      </section>
      <!--main content end-->
     <!-- 修改密码 -->
<div id="passwordLayer" >
<div class="form-group lc_layerClose">
	<strong style="float:left;font-size:18px;color:white;margin-top:10px;margin-left:10px;">修改密码</strong>
	<img src="${pageContext.request.contextPath}/statics/img/falses.png" class="lc_layerX"/>
</div>
<form class="form-horizontal" role="form">
	<div class="form-group">
		<label class="col-sm-2 control-label col-sm-offset-1">账号</label>
		<div class="col-sm-8">
			<p class="form-control-static"><span id="phone"></span></p>
		</div>
	</div>
	<div class="form-group">
		<label for="inputPassword" class="col-sm-2 control-label col-sm-offset-1">原密码</label>
		<div class="col-sm-8">
			<input type="password" class="form-control" id="Password" 
				   placeholder="原密码" maxlength="22">
		</div>
	</div>
	<div class="form-group">
		<label for="inputPassword" class="col-sm-2 control-label col-sm-offset-1">新密码</label>
		<div class="col-sm-8">
			<input type="password" class="form-control" id="newPassword" 
				   placeholder="新密码" maxlength="22">
		</div>
	</div>
	<div class="form-group">
		<label for="inputPassword" class="col-sm-2 control-label col-sm-offset-1">确认密码</label>
		<div class="col-sm-8">
			<input type="password" class="form-control" id="againPassword" 
				   placeholder="请再次输入密码" maxlength="22">
		</div>
	</div>
	<div class="form-group" style="float:right;margin-right:50px;">
		<input type="button" class="btn btn-primary" style="margin-right:15px;" onclick="updatePassword()" value="修改">
		<input type="button" class="btn btn-warning" onclick="closee()" value="取消">
	</div>
</form>
	<!-- <div class="panel body lc_alter">
	<form class="form-horizontal">
		<div class="form-group">
		<div class="form-group lc_alter">
		   	<div class="col-sm-2 control-label">账号</div>
		    <span class="label label-success" style="vertical-align: bottom;margin-left: 15px;"></span>
		</div>
		<div class="form-group lc_alter">
		   	<div class="col-sm-2 control-label">原密码</div>
		   	<div class="col-sm-5">
		      <input type="password" class="form-control" placeholder="原密码" style="width:200px;"/>
		    </div>
		</div>
		<div class="form-group lc_alter">
		   	<div class="col-sm-2 control-label">新密码</div>
		   	<div class="col-sm-5">
		      <input type="text" class="form-control" placeholder="新密码" style="width:200px;"/>
		    </div>
		</div>
	</form>
	</div> -->
	
</div>
      
      <!-- 模态框（Modal） -->
<div class="modal fade" id="wgComModal" tabindex="-1" role="dialog" aria-labelledby="myModalLabel"  aria-hidden="true">
    <div class="modal-dialog">
        <div class="modal-content" style="width:1000px;">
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
<!-- /.modal -->      
      
      
  </section>
  
  <!-- common js -->
  <%@include file="common/jssource.jsp" %>
  <!-- gototop -->
  <%@include file="common/gototop.jsp" %>
  </body>
    <script type="text/javascript">
    var menuId="";
      //初始化菜单
     $(document).ready(function(){
      initSystemMenu(); 
     });
    //初始化左侧菜单 目录
     function  initSystemMenu(){
  		 $.post("${pageContext.request.contextPath}/system/menuList",
  			   function(data){
	    	     $("#menuMain").empty().append(data);
	    	      //初始化菜单的链接
	    	     initSystemMenuSub(0);
	    	 
  	        }); 
  	   } 
</script>
    
    
    
   <script type="text/javascript">
   
   var userId = "";
    $(document).ready(function() {
    	appDownLoad();
		goMainIndex();
		getUserInfo();
}); 
    //获取头部用户信息
    function getUserInfo(){
    	$.post("${pageContext.request.contextPath}/sysMain/getUserInfo",
    		     function(data){
    		     $("#info").empty().append(data.username+"<"+data.posName+">");
    		     $("#orgName").empty().append(data.orgName);
    		      
    		     userId = data.userId;
    		     $("#phone").text(data.emplPhone);
    		     });

    }
 
    
    //跳转首页
    function goMainIndex(){
    	$.post("${pageContext.request.contextPath}/sysMain/goMainIndex",
    		     function(data){
    		     $("#mainData").empty().append(data);
    		       });
    };	
    
    function trim(str){ //删除左右两端的空格 
		return str.replace(/(^\s*)|(\s*$)/g, ""); 
	}    
    
  //APP下载
    function appDownLoad(){
    	$.ajaxSetup({contentType: 'application/x-www-form-urlencoded'});
			$.getJSON("${pageContext.request.contextPath}/WgAppversion/app",function(r){
			$("#Aapp").attr("href",r.AnUrl);
		}); 
    }; 
    
function updatePassword(){
	var tests = /^[0-9a-zA-Z]{6,22}$/;
	var password = $("#Password").val();
	var newPassword = $("#newPassword").val();
	var again = $("#againPassword").val();
	if(!tests.test(password)){
        layer.msg("请输入原始密码（最少6位数字）");
			return;
		}
		if(!tests.test(newPassword)){
            layer.msg("请输入新密码（最少6位数字）");
			return;
		}
		if(!tests.test(again)){
            layer.msg("请输入新密码（最少6位数字）");
			return;
		}
	if(trim(password) == ""){
        layer.msg("原密码不能为空！");
		return;
	}
	if(trim(newPassword) == ""){
        layer.msg("新密码不能为空！");
		return;
	}
	if(again==newPassword && again != "" && newPassword != ""){
		$.post("${pageContext.request.contextPath}/wgEmployee/updatePassword",{emplId:userId,password:password,newPassword:newPassword},
			function(data){
				if(data.code == 0){
                    layer.msg(data.msg);
					$("#passwordLayer").css({
						"display":"none"
					});
					window.location.href="${pageContext.request.contextPath}/login/logout";
				}else{
                    layer.msg(data.msg);
					
				}
			}
		);
	}else{
        layer.msg("请确认两次输入是否相同(密码不能为空)");
			return;
	}
}
function closee(){
	$("#Password").val(null);
	$("#newPassword").val(null);
	$("#passwordLayer").css({
		"display":"none"
	});
	$(".lc_version").css({
		"display":"none"
	});
	
}
    
    
function alertMes(){
    layer.msg("您没有选择派单方式，该工单已无效，请重新建工单！");
	commonMenuSend("/repairController/repairNew");
}    

function queryRepairDetail(repairCode){
	$("#wgRepairModal").modal('show');
	$.post("${pageContext.request.contextPath}/repairController/queryRepairDetail",{repairCode:repairCode},
			function(data){
		$("#wgRepairDetail").empty().html(data);
	});
}
    function outActive(menuId,event){
    	$(".hightOpen").removeClass("active");
    	$("#"+menuId).addClass("active");
    }
    function insideActive(menuId,event){
    	$(".menuSub").removeClass("active");	
    	$("#"+menuId).addClass("active");
    }
    
    
    function gotoHelp() {
    	commonMenuSend("/sysMain/gotoHelp",{});
	}
   </script>

</html>
