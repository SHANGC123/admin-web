<%@ page language="java" import="java.util.*" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
	<meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <meta name="description" content="">
    <meta http-equiv="X-UA-Compatible" content="IE=edge,chrome=1">
    <meta name="author" content="Mosaddek">
    <meta name="keyword" content="FlatLab, Dashboard, Bootstrap, Admin, Template, Theme, Responsive, Fluid, Retina">
    <%--<link rel="shortcut icon" href="img/favicon.html">--%>

    <title>报名-登录</title>

    <!-- Bootstrap core CSS -->
    <link href="${pageContext.request.contextPath}/statics/css/bootstrap.min.css" rel="stylesheet">
    <link href="${pageContext.request.contextPath}/statics/css/bootstrap-reset.css" rel="stylesheet">
    <!--external css-->
    <!-- Custom styles for this template -->
    <link href="${pageContext.request.contextPath}/statics/css/style.css" rel="stylesheet">
    <link href="${pageContext.request.contextPath}/statics/css/style-responsive.css" rel="stylesheet" />
	<link rel="stylesheet" href="${pageContext.request.contextPath}/statics/css/yz_login.css">
    <!-- HTML5 shim and Respond.js IE8 support of HTML5 tooltipss and media queries -->
    <!--[if lt IE 9]>
    <script src="${pageContext.request.contextPath}/statics/js/html5shiv.js"></script>
    <script src="${pageContext.request.contextPath}/statics/js/respond.min.js"></script>
	<!-- js confirm确认框 -->
	<style>
		.capslock{
			display:none;
		}
		html, body, .loginw { height:100%; }
		.loginw{
			height:auto;
			min-height:100%;
			_height:100%;
		}
		.loginm{
			padding-bottom:65px;
		}
	</style>
    <![endif]-->
</head>
<body  class="login-body">
	<div class="loginw">
		<div class="loginm">
	<div class="login_header text-center">
			<img src="${pageContext.request.contextPath}/statics/img/login/logo.png" alt=""><span>监考报名管理平台</span>
	</div>
	<div class="login_cont">
		<%--<img src="${pageContext.request.contextPath}/statics/img/login/loginbg.png" class="lc_img">--%>
	    <div class="container posr" style="height: 570px;">
	    	<div class="logincode  visible-md visible-lg">

	    	</div>
	      <div class="form-signin" style="background: #eceded;">
	        <div class="login-wrap">
				<div class="login-tips"></div>
				  <!-- Tab panes -->
				  <div class="tab-content">
				    <div role="tabpanel" class="tab-pane fade in active" id="home">
						 <form method="post" id="loginForm" name="loginForm">
		    	            <input type="text" name="userName" class="form-control" autocomplete="off"  onkeyup="this.value=this.value.replace(/[^\d]/ig,'')" placeholder="请输入手机号" autofocus="" id="userName" maxlength="11" >
				            <input type="password" name="password" class="form-control" placeholder="请输入密码" id="password" maxlength="16" minlength="6"/>
							 <div id="capital" style="display:none;">大写锁定已开启</div>
							 <div class="text-left logincheck">
							 	 <label class="checkbox-inline">
				                <input type="checkbox" value="remember-me" id="remember" style="display: block;margin-top:4px;" onclick="savePaw()"> 记住密码
								 </label>
					            <%--<a href="#profile" data-toggle="tab" class="lc_tab pull-right">手机验证码登录</a>--%>
							 </div>
				            <button class="btn btn-lg  btn-block btnlogin" type="submit" onclick="fn()">登 录</button>
		                </form>
				    </div>
				    <%--<div role="tabpanel" class="tab-pane fade  " id="profile">
					      <form method="post" id="loginSms" name="loginSms" novalidate="novalidate">
			    				<input type="text" name="phone" id="phone" class="form-control" autocomplete="off" onkeyup="this.value=this.value.replace(/[^\d]/ig,'')" placeholder="请输入手机号" autofocus="" maxlength="11">
					            <div class="input-group" style="margin-bottom:15px;">
								      <input type="text" name="smsCode" id="smsCode" onkeyup="this.value=this.value.replace(/[^\d]/ig,'')" maxlength="6" class="form-control" placeholder="请输入验证码" style="margin-bottom: 0;">
								      <div class="input-group-addon"><a href="javascript:settime();" class="getcode" id="smsCodeHtml">获取验证码</a> </div>
								</div>
								<div class="text-right" style="margin-bottom: 15px;">
									<a href="#home" class="lc_tab" data-toggle="tab">账号密码登录</a>
								</div>
					            <button class="btn btn-lg  btn-block btnlogin" type="submit" onclick="enter()">登 录</button>
						  </form>
				    </div>--%>
				  </div>
			</div>
	      </div>
	      <!-- form-signin e -->
	    </div>
	    <!-- form-signin e-->
    </div>
		</div>
		<%--loginm e--%>
	</div>
	<%--loginw e--%>
	<!--footer-->
	<%--visible-sm visible-md visible-lg--%>
	<div class="login_footer text-center ">
		<p>浏览器推荐使用谷歌 IE支持10以上版本</p>
	</div>

 <!-- js placed at the end of the document so the pages load faster -->
	<script src="${pageContext.request.contextPath}/statics/assets/js/jquery.min.js"></script>
	<script src="${pageContext.request.contextPath}/statics/js/bootstrap.min.js"></script>
	<script src="${pageContext.request.contextPath}/statics/js/jquery.scrollTo.min.js"></script>
	<script src="${pageContext.request.contextPath}/statics/js/jquery.nicescroll.js" type="text/javascript"></script>
	<script src="${pageContext.request.contextPath}/statics/js/jquery.validate.min.js"></script>
	<script	src="${pageContext.request.contextPath}/statics/js/jquery-confirm.js"></script>
	<script type="text/javascript" src="${pageContext.request.contextPath}/statics/js/jquery.cookie.js"></script>
	<script type="text/javascript" src="${pageContext.request.contextPath}/statics/js/jquery.base64.js"></script>
	<script src="${pageContext.request.contextPath}/statics/assets/layer/layer.js"></script>
    <!--common script for all pages-->
    <script src="${pageContext.request.contextPath}/statics/js/common-scripts.js"></script>
<script>

    /**
	 * 大写键盘提示！
     * @param id
     */
    function capitalTip(id){
        $('#' + id).after('<div class="capslock" id="capital_password"><span>大写锁定已开启</span></div>');
        var capital = false; //聚焦初始化，防止刚聚焦时点击Caps按键提示信息显隐错误

        // 获取大写提示的标签，并提供大写提示显示隐藏的调用接口
        var capitalTip = {
            $elem: $('#capital_'+id),
            toggle: function (s) {
                if(s === 'none'){
                    this.$elem.hide();
                }else if(s === 'block'){
                    this.$elem.show();
                }else if(this.$elem.is(':hidden')){
                    this.$elem.show();
                }else{
                    this.$elem.hide();
                }
            }
        }
        $('#' + id).on('keydown.caps',function(e){
            if (e.keyCode === 20 && capital) { // 点击Caps大写提示显隐切换
                capitalTip.toggle();
            }
        }).on('focus.caps',function(){capital = false}).on('keypress.caps',function(e){capsLock(e)}).on('blur.caps',function(e){

            //输入框失去焦点，提示隐藏
            capitalTip.toggle('none');
        });
        function capsLock(e){
            var keyCode = e.keyCode || e.which;// 按键的keyCode
            var isShift = e.shiftKey || keyCode === 16 || false;// shift键是否按住
            if(keyCode === 9){
                capitalTip.toggle('none');
            }else{
                //指定位置的字符的 Unicode 编码 , 通过与shift键对于的keycode，就可以判断capslock是否开启了
                // 90 Caps Lock 打开，且没有按住shift键
                if (((keyCode >= 65 && keyCode <= 90) && !isShift) || ((keyCode >= 97 && keyCode <= 122) && isShift)) {
                    // 122 Caps Lock打开，且按住shift键
                    capitalTip.toggle('block'); // 大写开启时弹出提示框
                    capital = true;
                } else {
                    capitalTip.toggle('none');
                    capital = true;
                }
            }
        }
    };


    $(function () {
        var userName = $.cookie('user_name');
        var password = $.cookie('pwd');

        if (typeof(userName) != "undefined" && typeof(password) != "undefined" && userName != '' && password != '') {
            $("#userName").val(userName);
            $("#password").val($.base64.decode(password));
            $("#remember").attr("checked", true);
        }
        //调用提示
        capitalTip('password');

    });

    function enter(){
        var tests = /^1(3|4|5|7|8|9)\d{9}$/;
        var phone = $("#phone").val();
        var verify = $("#smsCode").val();
        var codeTest = /\d{6}/;
        if(!tests.test(phone)){
            layer.msg("请输入正确手机号码");
            return false;
        }
        if(!codeTest.test(verify)){
            layer.msg("请输入正确验证码");
            return false;
        }
        return true;

    }

    //记住密码

    function savePaw() {
        if (!$("#remember").attr("checked")) {
            $.cookie('user_name', '', {
                expires : -1
            });
            $.cookie('pwd', '', {
                expires : -1
            });
        }
    }

    function saveCookie() {
        if ($("#remember").prop("checked")) {
            var pwd = $("#password").val();
            $.cookie('user_name', $("#userName").val(), {
                expires : 7
            });
            $.cookie('pwd', $.base64.encode(pwd), {
                expires : 7
            });
        }else{
			$.cookie('user_name','');
			$.cookie('pwd','');
		}
    }

    function fn(){
        var tests = /^1(3|4|5|7|8|9)\d{9}$/;
        var userName = $("#userName").val();
        var password = $("#password").val();
        var codeTest =/^[a-zA-Z0-9!@#$%^&*?]{6,16}$/;
        if(!tests.test(userName)){
            layer.msg("请输入正确账号(手机号)");
            return false;
        }
        if(!codeTest.test(password)){
            layer.msg("密码格式不正确");
            return false;
        }
		saveCookie();
        return true;
    }

    function appDownLoad(){
        $.ajaxSetup({contentType: 'application/x-www-form-urlencoded'});
        $.getJSON("/WgAppversion/app",function(r){
            $("#Aapp").attr("href",r.AnUrl);
        });
    }



    var countdown = 60;
    var flag=1;
    /*function settime() {
        if(flag==1){
            flag=2;
            $.post("${pageContext.request.contextPath}/login/sendSms",{phone:$("#phone").val()},function(result){
                if(result.code==0){daojishi();}else {layer.msg(result.msg);flag=1; }
            },"json");
        }
    }*/
    /*function daojishi(){
        if (countdown == 0) {
            $("#smsCodeHtml").empty().html("获取短信验证码");
            countdown = 60;flag=1;
        } else {
            $("#smsCodeHtml").empty().html(countdown+"秒后可重新获取");
            countdown--;

            setTimeout(function() {
                daojishi();
            }, 1000);
        }

    }*/

    //图片验证码
//    $("#getYzm")
//        .click(
//            function() {
//                var url = "/common/getSysManageLoginCode?t=tsx"
//                    + Math.random() + 123;
//                this.src = url;
//            }).click().show();

    //页面加载初始化时候 ----对表单输入框 进行增加验证 --并设定验证通过够执行流程
    $(document)
        .ready(
            function () {
                // 在键盘按下并释放及提交后验证提交表单
                $("#loginForm")
                    .validate(
                        {
                            // 验证规则
                            rules: {
                                userName: {
                                    required: true,
                                    minlength: 11,
                                    digits: true
                                },
                                password: {
                                    required: true,
                                    minlength: 6,
                                    maxlength: 16
                                },
                                imageCode: {
                                    required: true,
                                    minlength: 4
                                }
                            },
                            messages: {
                                userName: {
                                    required: "手机号码不能为空",
                                    minlength: "",
                                    digits: ""
                                },
                                password: {
                                    required: "密码不能为空",
                                    minlength: "",
                                    maxlength: ""
                                },
                                imageCode: {
                                    required: "",
                                    minlength: ""
                                }
                            },
                            submitHandler: function (form) {
                                if(!fn()) return;
                                //验证通过后 走此出业务流程  使用整体提交表单属性
                                $.post("${pageContext.request.contextPath}/login/userName", $('#loginForm').serialize(),
                                    function (data) {
                                        if (data.code == 0) {
                                            window.location.href = ''
                                                + data.forwardUrl;
                                        } else {
                                            layer.msg(data.msg);
                                        }
                                    }, "json");
                            }
                        });
                //存储密码
                var strName = localStorage.getItem('userName');
                var strPass = localStorage.getItem('password');
                if (strName) {
                    $('#user').val(strName);
                }
                if (strPass) {
                    $('#pass').val(strPass);
                }

                $("#loginSms")
                    .validate(
                        {// 验证规则
                            rules: {
                                phone: {required: true, minlength: 11, digits: true},
                                smsCode: {required: true, minlength: 4, maxlength: 6}
                            },
                            messages: {
                                phone: {
                                    required: "",
                                    minlength: "",
                                    digits: ""
                                },
                                smsCode: {
                                    required: "",
                                    minlength: "",
                                    maxlength: ""
                                }
                            },
                            submitHandler: function (form) {
                                if(!enter()){return;};
                                //验证通过后 走此出业务流程  使用整体提交表单属性
                                $.post("${pageContext.request.contextPath}/login/smsLogin",
                                    $('#loginSms')
                                        .serialize(),
                                    function (data) {
                                        if (data.code == 0) {
                                            window.location.href = ''
                                                + data.forwardUrl;
                                        } else {

												layer.msg(data.msg);

                                        }
                                    }, "json");
                            }
                        });
//                appDownLoad();

            });

//    document.getElementsByTagName('loginForm')[0].onkeydown = function(e){
//        var e = e || event;
//        var keyNum = e.which || e.keyCode;
//        return keyNum == 13 ? false : true;
//    };
//    document.getElementsByTagName('loginSms')[0].onkeydown = function(e){
//        var e = e || event;
//        var keyNum = e.which || e.keyCode;
//        return keyNum==13 ? false : true;
//    };

    $(function() {
        $('#myTab li:eq(0) a').tab('show');
    });

</script>
</body>
</html>
