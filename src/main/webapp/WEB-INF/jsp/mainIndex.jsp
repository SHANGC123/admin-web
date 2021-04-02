<%@ page language="java" import="java.util.*" pageEncoding="UTF-8"%>
<%@ include file="/WEB-INF/jsp/common/taglibs.jsp"%>
<style>
    a{
        color: #1d90ff;
    }
    /*	.wrapper,#main-content{height: 95%;}*/
    #main-content{
        height: 100%;
        background: url("${ctx}/static/img/homepagebg.png") no-repeat center center;
        background-size:cover;
    }

</style>
<div class="main-content" >
    <div class="homepage">
        <section class="panel panel-default boxshadow">
            <header class="panel-heading">登录时间 &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;您好${manager.nickName}，<span style="color: #ef703d;">欢迎进入鼎冠家云平台</span></header>
           
            <div class="panel-body fz14">
                <p>本次登录时间 &nbsp;<span><fmt:formatDate value="${loginTime}" pattern="yyyy-MM-dd HH:mm:ss"></fmt:formatDate></span></p>
            </div>
        </section>
        <section class="panel panel-default boxshadow">
            <header class="panel-heading">产品使用说明文档</header>
            <div class="panel-body fz14">
                <p>1.点击下载 &nbsp;<a href="" target="_blank">鼎冠家操作手册</a></p>
            </div>
        </section>
    </div>
</div>