package com.guet.mybatis.test;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.guet.mybatis.mapper.EmpMapper;
import com.guet.mybatis.pojo.Emp;
import com.guet.mybatis.utils.SqlSessionUtil;
import org.apache.ibatis.session.SqlSession;
import org.junit.Test;

import java.util.List;

/**
 * @Author: zengyufeng
 * @DateTime: 2023/8/10 19:41
 * @Description: TODO
 **/
public class PageTest {

    /*
    PageInfo{
       pageNum=1, pageSize=4, size=4,
       startRow=1, endRow=4, total=23, pages=6,
       list=Page{count=true, pageNum=1, pageSize=4,
       startRow=0, endRow=4, total=23, pages=6, reasonable=false, pageSizeZero=false}
       [Emp{empId=1, empName='lucy', age=20, gender='女', deptId=1},
       Emp{empId=2, empName='李四', age=24, gender='男', deptId=2},
       Emp{empId=3, empName='王五', age=25, gender='男', deptId=3},
       Emp{empId=4, empName='赵六', age=26, gender='男', deptId=1}],
       prePage=0, nextPage=2, isFirstPage=true, isLastPage=false, hasPreviousPage=false,
       hasNextPage=true, navigatePages=4, navigateFirstPage=1, navigateLastPage=4,
       navigatepageNums=[1, 2, 3, 4]}
*/
    @Test
    public void testPage() {
        SqlSession sqlSession = SqlSessionUtil.getSqlSession();
        EmpMapper mapper = sqlSession.getMapper(EmpMapper.class);
//        查询功能-分页
        Page<Object> page = PageHelper.startPage(5, 4);
        List<Emp> list = mapper.selectByExample(null);
//        查询功能之后可以获取分页相关的所有数据
        PageInfo<Emp> pageInfo = new PageInfo<>(list, 5);
        list.forEach(System.out::println);
        System.out.println(pageInfo);
    }
}
