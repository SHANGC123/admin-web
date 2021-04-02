<%@ page language="java" import="java.util.*" pageEncoding="UTF-8"%>
<a href="#" class="scroll-to-top hidden-print"><i class="fa icon-arrow-up fa-lg"></i></a>
<script>
//go to top
$(".scroll-to-top").click(function()	{
	$("html, body").animate({ scrollTop: 0 }, 600);
	      return false;
      });
  $(window).scroll(function(){

       var position = $(window).scrollTop();

       if(position >= 300)	{
          $('.scroll-to-top').addClass('active');
       }
       else	{
          $('.scroll-to-top').removeClass('active');
       }
  });
  
  
</script>