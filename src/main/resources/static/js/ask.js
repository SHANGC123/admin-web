

//题型选择事件
function subStyle(d){
    grade = $("#question_box > li").length + 1;//题号
    nm+=grade;
    var edita='<div class="operationH" >'+
                    '<a href="javascript:;" class="cq_add" >'+
                      '<i class="add-icon-active"></i></a>'+
                    '<a class="Del" href="javascript:;"><i class="del2-icon-active"></i></a>'+
                '</div>';
     var xuanSort='';
    if(d==1){//1代表单选
    
      norhd='单选题';
      xuanSort='<dd><input type="radio" id="rdo'+nm+grade+'" name="radio_'+nm+'">'+
       '<label class="T_edit_min" for="rdo'+nm+grade+'" name="option">请编辑选项</label></dd>';
      
    }else if(d==2){//2代表多选
      norhd='多选题';
      xuanSort='<dd><input type="checkbox" id="chk'+nm+grade+'" name="radio_'+nm+'">'+
       '<label class="T_edit_min" for="chk'+nm+grade+'" name="option" >请编辑选项</label></dd>';
     
    }else if(d==3){//3代表单项添空题
      norhd='填空题';
      xuanSort='<dd><input type="text" class="form-control" disabled placeholder = "填空内容不允许输入..."></dd>';
    }else if(d==4){//4代表描述题
      norhd='描述说明';
      xuanSort='';
    }else if(d==5){//5代表图片选择题
      norhd='图片选择题';
      xuanSort='<dd><a class="btn btn-info vam" onclick="checkImgSize(this);" id="upload'+nm+'">图片上传</a></dd>';
      var htmlli='<li data_t='+d+' id="li'+nm+'"><dl><dt><span class="mr5"><i class="num">'+grade+'</i>.</span><label class="th4 q_title" name="question">'+norhd+'</label></dt>'+xuanSort+'</dl>'+edita+'</li>';
      $('#question_box').append(htmlli)  ;
      $("[id^='upload']").each(function(){//遍历每一个‘图片上传’,根据id初始化
        var _id=$(this).attr('id');
         init(_id,nm);
      })
    //scrollto
      if($("#li"+nm).offset().top>$(window).height()){
    		$('html, body').stop(true).animate({
                   scrollTop: $("#li"+nm).offset().top
                  /*scrollTop: Math.floor($("#con").offset().top/$(window).height())*$(window).height()*/
              }, 500);
    		
    	}else{
    		
    		$('html, body').animate({
                  scrollTop: 0
              }, 500);
    	}
      return;//函数终止执行,即不再重复执行最后那两句var htmlli='......'和$('#question_box').append(htmlli);
    }else if(d==6){//6代表打分题
      norhd='打分题';
      xuanSort='<dd><label class="T_edit_min starspan mr10">请编辑选项</label><span class="star"><img src="/proprietor_manager/statics/img/question/star-off.png" alt="1" title="bad">&nbsp;<img src="/proprietor_manager/statics/img/question/star-off.png" alt="2" title="poor">&nbsp;<img src="/proprietor_manager/statics/img/question/star-off.png" alt="3" title="regular">&nbsp;<img src="/proprietor_manager/statics/img/question/star-off.png" alt="4" title="good">&nbsp;<img src="/proprietor_manager/statics/img/question/star-off.png" alt="5" title="gorgeous"><input type="hidden" name="score"></span></dd>'

    }else if(d==7){//7代表业主签字
      norhd='签字';
      xuanSort='<dd><div onclick="signname()" class="signowner" >签字点这里</div></dd>'
    }
    var htmlli='<li data_t='+d+' id="li'+nm+'"><dl><dt><span class="mr5"><i class="num">'+grade+'</i>.</span><label class="th4 q_title" name="question">'+norhd+'</label></dt>'+xuanSort+'</dl>'+edita+'</li>';
    $('#question_box').append(htmlli);
    //scrollto
    if($("#li"+nm).offset().top>$(window).height()){
  		$('html, body').stop(true).animate({
                 scrollTop: $("#li"+nm).offset().top
                /*scrollTop: Math.floor($("#con").offset().top/$(window).height())*$(window).height()*/
            }, 500);
  		
  	}else{
  		
  		$('html, body').animate({
                scrollTop: 0
            }, 500);
  	}

}



//ajaxupload初始化
function init(id,m){//参数m标识radio的name
      new AjaxUpload("#"+id, {
          action: "../UploadController/upload",
          name: "file",
          autoSubmit:true,
          responseType:"json",
          onSubmit:function(file, extension){
              if (!(extension && /^(jpg|jpeg|png|gif)$/.test(extension.toLowerCase()))){
                layer.msg("只支持jpg、png、gif格式的图片！");
                  return false;
              }
              var imgSize=$("#"+id).parent().find("div[class='imgbox posr text-center vam']").length;
              if(imgSize>=8){
            	  layer.msg("最多上传8张图片选项！");
            	  return false;
              }
          },
          onComplete : function(file, r){
              if(r.code == 0){
                $('#'+id).before("<div class='imgbox posr text-center vam'><img  src='"+r.url+"'> <span class='imgclose' onclick='closeImage(this)'>x</span><div class='askupimg'><input type='radio' name='imgradio"+m+"'></div></div>");
                layer.msg("上传成功！",{icon: 1});
              }else{
                layer.msg(r.msg,{icon: 2});
              }
          }
      
      })
    
}


//编辑
$(document).on('click','.q_title,.T_edit_min,.p_title',function(){
    var td=$(this); //为后面文本框变成文本铺垫
    var text=$(this).text();
    var addinput='';
    // var delop='<a class="Deloption" href="javascript:;"><i class="del2-icon-active"></i></a>';
    addinput=$('<input type="text" class="edit form-control"  maxlength="100" value="'+text+'">');
    $(this).html( addinput );

    $('input.edit').click(function(){
        return false;
    }); //阻止表单默认点击行为

    $('input.edit').select(); //点击自动全选中表单的内容
    $('input.edit').blur(function(){
        var nextxt=$(this).val();
        //编辑选项时为空 删除该项
        if($(this).val()==''||$(this).val()==null || $(this).val().trim()==""){
          var _this=$(this);
           if(td.hasClass('T_edit_min')){//如果点击的是选项
              if(_this.parents('dl').children('dd').length>1){
                _this.parents('dd').remove();
              }else{
                // alert('选项至少有一项')
                td.html('请编辑选项')
              }
           }else{
            td.html('请编辑标题');
           }
        }
        else{
          td.html(nextxt);
        }
        
    }); 

})
//删除题目
$(document).on('click','.Del',function(){

var parli=$(this).parent('.operationH').parent('li');
var xh_num = 0;
 parli.remove();
$("#question_box").find("li").each(function() {
    $("#question_box").children("li").eq(xh_num).find(".num").text(xh_num+1);
    xh_num++;
});
})
//删除一行
//$(document).on('click','.Deloption',function(){
//   alert(1)

     
//})
//增加选项  
$(document).on('click','.cq_add',function(){
    var data_t = $(this).parents('li').attr('data_t');
   
    var last=$(this).parents('li').find('dl dd:last-child input');
    // alert(last.attr('type'))

      var inputname=last.attr('name');
      // alert(inputname)
      var inputid=last.attr('id');
      var newinputid=nm+grade+inputid;
      var ht='';

    if(data_t=='1'){//单选
      ht='<input type="radio" id="'+newinputid+'" name='+inputname+'><label class="T_edit_min" for='+newinputid+' name="option">请编辑选项</label>'
      
    }else if(data_t=='2'){//多选
       ht='<input type="checkbox" id="'+newinputid+'" name='+inputname+'><label class="T_edit_min" for='+newinputid+' name="option">请编辑选项</label>'
      
    }else if(data_t=='6'){//打分
      // var n=$(this).parents('li').find('dl dd').length;
      ht='<label class="T_edit_min starspan mr10">请编辑选项</label><span class="star"><img src="/proprietor_manager/statics/img/question/star-off.png" alt="1" title="bad">&nbsp;<img src="/proprietor_manager/statics/img/question/star-off.png" alt="2" title="poor">&nbsp;<img src="/proprietor_manager/statics/img/question/star-off.png" alt="3" title="regular">&nbsp;<img src="/proprietor_manager/statics/img/question/star-off.png" alt="4" title="good">&nbsp;<img src="/proprietor_manager/statics/img/question/star-off.png" alt="5" title="gorgeous"><input type="hidden" name="score"></span>';
    }else{
      return;
    }
    $(this).parents('li').find('dl').append('<dd>'+ht+'</dd>')
});


$(document).ready(function(e) {
      //鼠标放上显示添加删除按钮
      $('.dragwen').on('mouseenter','li',function(){
        var _this=$(this);
        var eda=_this.find('.operationH >a');
        var data_t=_this.attr('data_t');
        if(data_t=='3' || data_t=='4'||data_t=='7'||data_t=='5'){//如果是填空题或描术题或业主签字不显示添加选项按钮
          eda.not('.cq_add').show();
        }else{

          eda.show();
        }
      })
      //鼠标离开隐藏添加删除按钮
      $('.dragwen').on('mouseleave','li',function(){
        $(this).find('.operationH >a').hide();
      })


     
})

    