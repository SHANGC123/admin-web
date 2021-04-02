<%@ page language="java" import="java.util.*" pageEncoding="UTF-8"%>
  <!-- HTML5 shim and Respond.js IE8 support of HTML5 tooltipss and media queries -->
    <!--[if lt IE 9]>
      <script src="${pageContext.request.contextPath}/statics/js/html5shiv.js"></script>
      <script src="${pageContext.request.contextPath}/statics/js/respond.min.js"></script>
    <![endif]-->
     <!-- js placed at the end of the document so the pages load faster -->
    <script src="${pageContext.request.contextPath}/statics/assets/js/jquery.min.js"></script>
    <script src="${pageContext.request.contextPath}/statics/js/bootstrap.min.js"></script>
    <script src="${pageContext.request.contextPath}/statics/js/jquery.scrollTo.min.js"></script>
    <script src="${pageContext.request.contextPath}/statics/js/jquery.nicescroll.js" type="text/javascript"></script>
    <script src="${pageContext.request.contextPath}/statics/js/jquery.sparkline.js" type="text/javascript"></script>
    <script src="${pageContext.request.contextPath}/statics/js/owl.carousel.js" ></script>
    <script src="${pageContext.request.contextPath}/statics/js/jquery.customSelect.min.js" ></script>
    <script src="${pageContext.request.contextPath}/statics/js/bootstrap-paginator.min.js"></script>
    <script src="${pageContext.request.contextPath}/statics/js/jquery.validate.min.js"></script>
    <script src="${pageContext.request.contextPath}/statics/js/My97DatePicker/WdatePicker.js"></script>
    <script src="${pageContext.request.contextPath}/statics/js/bootstrapValidator.js"></script>
<!-- js confirm确认框 -->
<script src="${pageContext.request.contextPath}/statics/js/jquery-confirm.js"></script>
<script src="${pageContext.request.contextPath}/statics/assets/layer/layer.js"></script>
<script src="${pageContext.request.contextPath}/statics/assets/ztree/jquery.ztree.core.js"></script>
<script src="${pageContext.request.contextPath}/statics/assets/ztree/jquery.ztree.excheck.min.js"></script>
<!-- 时间插件 -->
<script src="${pageContext.request.contextPath}/statics/js/jedate/jquery.jedate.js"></script>
<script src="${pageContext.request.contextPath}/statics/js/common-scripts.js"></script>

<!-- 	表格控件 -->
<script src="${pageContext.request.contextPath}/statics/plugin/bootstrap-table.min.js"></script>
<script src="${pageContext.request.contextPath}/statics/plugin/bootstrap-table.js"></script>
<script src="${pageContext.request.contextPath}/statics/plugin/bootstrap-table-zh-CN.min.js"></script>

<!--分页-->
<script src="${pageContext.request.contextPath}/statics/js/query.js"></script>
<script src="${pageContext.request.contextPath}/statics/js/paging.js"></script>
<script src="${pageContext.request.contextPath}/statics/js/multiple-select.js"></script>
<!-- <script src="//cdn.bootcss.com/jquery-cookie/1.4.1/jquery.cookie.min.js"></script> -->
<script type="text/javascript" src="${pageContext.request.contextPath}/statics/js/jquery.cookie.js"></script>
<%-- <script src="${pageContext.request.contextPath}/statics/js/jquery.autocomplete.js"></script> --%>
<script type="text/javascript">
var  pageNumber=1;  //通用分页 当前页
var  pageSize=10;	//默认查询条件;
var  flagrefalsh=1;//标识是从左边菜单点进来的主页面还是编辑完成以后调转到主页面的
  /**
   * 用于商超优惠页面小区的确认
   * */
  var discount_communityId=0;

var hight=1;
 //左侧通用调用链接 填充右侧主页面
function  commonMenuSend(url){	
pageNumber=1;
pageSize=10;
var index2 = layer.load(0, {shade: false});
 // startCommonLoading();
  $.ajax({  async:true,   
                    cache:false,   
                    timeout:8000,   
                    type:"POST",   
                    url:'${pageContext.request.contextPath}'+url,   
                    error:function(jqXHR, textStatus, errorThrown){
                      layer.close(index2);
                      
                   	layer.open({ title : '温馨提示：', content :'对不起，资源超时未响应!', });
                     },   
                    success:function(msg){ 
                     layer.close(index2);
                       $("#mainData").empty().html(msg);
                    }   
               });   
}
//左侧通用调用链接，填充右侧主页面 
function commonMenuSend(url,param){ //默认刷新页面走
 $.post('${pageContext.request.contextPath}'+url,param,function(data){
	 
       var wSize = $(window).width();
       if (wSize <= 768) {
           hideSiderBar();
       }
     $("#mainData").empty().html(data);
 	});
}
 
 
var index ;

 //通用等待发起函数
 function startCommonLoading(){
   index = layer.load(1, {
  				shade: [0.5,'#fff'] //0.1透明度的白色背景
				});
 }
 //通用等待结束函数 必须与发起函数成对出现
  function  endCommonLoading(){
   layer.close(index);
  }
     //打开模态框 并赋值标题
     function  openCommonModal(modalTitle){
     $("#wgComModal").modal({
	  keyboard: false,backdrop:'static',show:true
      });
      //赋值模态框标题
      $("#wgComModalLabel").empty().append(modalTitle);
     }

  function  openElectricCardBuyQRCode(modalTitle){
      $("#electricCardBuy").modal({
          keyboard: false,backdrop:'static',show:true
      });
      //赋值模态框标题
      $("#electricCardBuyQRCodeLable").empty().append(modalTitle);
  }

  function  hideElectricCardBuyQRCode(){
      $("#electricCardBuy").modal("hide");
  }

     function  hideCommonModal(){
      $("#wgComModal").modal("hide");
     }
     
     
     function openMenuZtree(id) {
	 openCommonModal("角色分配权限");

	 $.post("${pageContext.request.contextPath}/system/menuZtree",{roleId:id},
  			   function(data){
				 $("#wgComMain").empty().html(data);
  	          });
	}
	
     function openOrginfoZtree(id) {
    	 openCommonModal("组织机构管理");   
    	 $.post("${pageContext.request.contextPath}/wgorginfo/menuZtree",
      			   function(data){
    				 $("#wgComMain").empty().html(data);
      	          });
    	}

     function getComInfo(divId){
 		$.get("${pageContext.request.contextPath}/flashSaleGoods/communityInfo",function(data){
 			var tbody = "<option value='' selected='selected'>全部</option>";
// 			console.log(data.list);
 			 $.each(data.list,function(n,value) {   
 		           var trs ="<option value='"+value.comId+"'>"+value.comName+"</option>";  
 		             tbody += trs;
 		           });  
 		      $("#"+divId).empty().append(tbody);
 		     var text = $.cookie('text');
 			var selectaa=$.cookie('comId');
 			console.log(selectaa)
 			$("#text").val(text);
 			$('#comInfo').val(selectaa);
 		});	
 	}
     function getStewardInfo(divId){
 		$.get("${pageContext.request.contextPath}/user/stewardInfo",function(data){
 			var tbody = "<option value='' selected='selected'>全部</option>";
 			console.log(data.list);
 			 $.each(data.list,function(n,value) {   
 		           var trs ="<option value='"+value.stewardNo+"'>"+value.name+"</option>";  
 		             tbody += trs;
 		           });  
 		      $("#"+divId).empty().append(tbody);
 		});	
 	}
     
     function getSupInfo(divId){
  		$.get("${pageContext.request.contextPath}/goodsBlockConfig/queryAllSupInfo",function(data){
  			var tbody = "<option value='' selected='selected'>请选择</option>";
  			 $.each(data.list,function(n,value) {   
  		           var trs ="<option value='"+value.id+"'>"+value.enterpriseName+"</option>";  
  		             tbody += trs;
  		           });  
  		      $("#"+divId).empty().append(tbody);
  		});	
  	} 
     
     
   //格式化时间 
     function getMyDate(str){  
         var oDate = new Date(str),  
         oYear = oDate.getFullYear(),  
         oMonth = oDate.getMonth()+1,  
         oDay = oDate.getDate(),  
         oHour = oDate.getHours(),  
         oMin = oDate.getMinutes(),  
         oSen = oDate.getSeconds(),  
         oTime = oYear +'-'+ getzf(oMonth) +'-'+ getzf(oDay) +' '+ getzf(oHour) +':'+ getzf(oMin) +':'+getzf(oSen);//最后拼接时间  
         return oTime;  
     }; 
     function getzf(num){  
         if(parseInt(num) < 10){  
             num = '0'+num;  
         }  
         return num;  
     }


//格式化时间
function getMyYMDDate(str) {
    if (str == null || str == "") {
        return '';
    }
    var oDate = new Date(str),
        oYear = oDate.getFullYear(),
        oMonth = oDate.getMonth() + 1,
        oDay = oDate.getDate(),
        oTime = oYear + '-' + getzf(oMonth) + '-' + getzf(oDay);//最后拼接时间
    return oTime;
}
     // 如：{Name:'摘取天上星',position:'IT技术'}
// ps:注意将同名的放在一个数组里

	function getFormJson(form) {
		var o = {};
		var a = $(form).serializeArray();
		$.each(a, function() {
			if (o[this.name] !== undefined) {
				if (!o[this.name].push) {
					o[this.name] = [ o[this.name] ];
				}
				o[this.name].push(this.value || '');
			} else {
				o[this.name] = this.value || '';
			}
		});
		return o;
	}
	/* 扫描二维码弹出层 start*/
	$("#lc_indexApp").click(function(){
		$(".lc_ss").css("display","block");
		$(".lc_version").css("display","block");
	});
	$(".lc_false").click(function(){
		$(".lc_ss").css("display","none");
		$(".lc_version").css("display","none");
	});
	$(".lc_android").mouseover(function(){
		$(".lc_android").css({
			"background":"#2baf2b",
		});
		$("#Aapp").css({
			"color":"white"
		});
	});
	$(".lc_android").mouseout(function(){
		$(".lc_android").css({
			"background":"white",
		});
		$("#Aapp").css({
			"color":"#666666"
		});
	});

	$(".lc_ios").mouseover(function(){
		$("#ios").css({
			"color":"white"
		});
		$(".lc_ios").css({
			"background":"#2baf2b"
		});
	});
	$(".lc_ios").mouseout(function(){
		$("#ios").css({
			"color":"#666666"
		});
		$(".lc_ios").css({
			"background":"white"
		});
	});
	$(".lc_ios").click(function(){
		window.open("https://itunes.apple.com/us/app/七彩芯员工端/id1252887550?l=zh&ls=1&mt=8");
	});
	/* 扫描二维码弹出层 end*/
	/*修改密码*/
	 $("#alter").click(function(){
	 	$("#passwordLayer").css({
	 		"display":"block"
	 	});
	 	$(".lc_version").css({
	 		"display":"block"
	 	});
      }); 
      $(".lc_layerX").click(function(){
      	$("#passwordLayer").css({
	 		"display":"none"
	 	});
	 	$(".lc_version").css({
	 		"display":"none"
	 	});
      });

/***
 * 加载select 选项内容
 * @param url
 * @param idName
 * @param idField
 * @param nameField
 */
function getSelectOptions(uri, idName, idField, nameField,selectValue) {
    $.get("${pageContext.request.contextPath}" + uri, function (data) {
        console.info(data);
        var htmlValue  = "<option value=''>" + '请选择' + "</option>";
        for (var i = 0; i < data.length; i++) {
            htmlValue += "<option value='" + data[i][idField] + "'>" + data[i][nameField] + "</option>";
        }
        $("#" + idName).empty().append(htmlValue);
        $('#'+idName).val(selectValue);
    });
}


//查询条件保存至本地环境中，且指定存储路径
// path 指定业务功能模块
//给select回写值：通过text--$('#comInfo option:contains("美好时光")').attr('selected',true);通过value--$('#comInfo').val('12')
/* var param = {
	        pageindex : this.pageNumber,
	        pageSize :  this.pageSize,
	        text:$("#text").val(),
	        comId:$("#comInfo").val(),
	        startTime:$("#startTime").val(),
			endTime:$("#endTime").val()
	    }; 
	    //取cookie
	    var userName = $.cookie('user_name');
        var password = $.cookie('pwd');
        //设置cookie
        $.cookie('user_name', $("#userName").val(), {
            expires : 7
        });
        //删除cookie
         $.cookie(COOKIE_NAME, null, { path: '/' }); 
        
         $.cookie('the_cookie', '', { expires: -1 }); // 删除 cookie
	    */
function  cookieAddQueryParame(params,domain,path){
	
	$.each(params, function(key, value) {
		$.cookie(key,value, {domain:domain,path:'/'+path,expires: 0.1});  
	});
	
	
}

         //读取指定cookie对象并删除
function  cookieQueryAndDel(params,domain,path){
	    	$.each(params, function(key, value) {
	    		 $.cookie(key, '', {domain:domain,path:'/'+path, expires: -1 }); // 删除 cookie
	    	});
	    }

//读取指定cookie对象并保存值
function   cookieQueryAndSave(params,domain,path){
	    	$.each(params, function(key, value) {
	    		$("#"+key).val($.cookie(key));//获取cookie值并赋值到相应搜索条件输入框值
	    	});
	     
	    }
         
/**
 * table参数列表
 * @type {{method: string, dataType: string, contentType: string, cache: boolean, striped: boolean, clickToSelect: boolean, showColumns: boolean, pagination: boolean, showToggle: boolean, cardView: boolean, minimumCountColumns: number, pageNumber: number, pageSize: number, pageList: [*], uniqueId: string, showExport: boolean, showRefresh: boolean, exportDataType: string, paginationPreText: string, paginationNextText: string, toolbar: string, toolbarAlign: string, buttonsAlign: string, sidePagination: string, url: string, width: number, queryParams: null, responseHandler: null, columns: Array}}
 */
var tableInitParams = {
    method: 'POST',
    dataType: 'json',
    contentType: "application/x-www-form-urlencoded",
    cache: false,
    striped: true, //是否显示行间隔色

    clickToSelect:true,
    showColumns: true,	//
    pagination: true,	//设置为 true会在表格底部显示分页条
    showToggle: false,   //名片格式
    cardView: false,//设置为True时显示名片（card）布局
    minimumCountColumns: 2,   //最小显示列数
    // queryParamsType: "limit",
    pageNumber: 1,                       //初始化加载第一页，默认第一页
    pageSize: 10,                       //每页的记录行数（*）
    pageList: [10, 25, 50, 100],        //可供选择的每页的行数（*）
    uniqueId: "menuId",                     //每一行的唯一标识，一般为主键列
    showExport: true,
    showRefresh: true,
    exportDataType: 'all',
    paginationPreText: '上一页',
    paginationNextText: '下一页',
    toolbar: '#toolbar1',//指定工作栏
    toolbarAlign: 'right',//工具栏对齐方式
    buttonsAlign: 'right',//按钮对齐方式
    sidePagination: "server",
    url:"",
    width:0,
    queryParams:null,
    responseHandler:null,
    columns:[]
};
</script>
