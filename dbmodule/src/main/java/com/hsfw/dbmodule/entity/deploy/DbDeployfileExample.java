package com.hsfw.dbmodule.entity.deploy;

import java.util.ArrayList;
import java.util.List;

/**
 * 
 * 
 * @author fuce
 * @email 
 * @date 2019-08-21 11:27:31
 */
public class DbDeployfileExample {

    protected String orderByClause;

    protected boolean distinct;

    protected List<Criteria> oredCriteria;

    public DbDeployfileExample() {
        oredCriteria = new ArrayList<Criteria>();
    }

    public void setOrderByClause(String orderByClause) {
        this.orderByClause = orderByClause;
    }

    public String getOrderByClause() {
        return orderByClause;
    }

    public void setDistinct(boolean distinct) {
        this.distinct = distinct;
    }

    public boolean isDistinct() {
        return distinct;
    }

    public List<Criteria> getOredCriteria() {
        return oredCriteria;
    }

    public void or(Criteria criteria) {
        oredCriteria.add(criteria);
    }

    public Criteria or() {
        Criteria criteria = createCriteriaInternal();
        oredCriteria.add(criteria);
        return criteria;
    }

    public Criteria createCriteria() {
        Criteria criteria = createCriteriaInternal();
        if (oredCriteria.size() == 0) {
            oredCriteria.add(criteria);
        }
        return criteria;
    }

    protected Criteria createCriteriaInternal() {
        Criteria criteria = new Criteria();
        return criteria;
    }

    public void clear() {
        oredCriteria.clear();
        orderByClause = null;
        distinct = false;
    }

    protected abstract static class GeneratedCriteria {
        protected List<Criterion> criteria;

        protected GeneratedCriteria() {
            super();
            criteria = new ArrayList<Criterion>();
        }

        public boolean isValid() {
            return criteria.size() > 0;
        }

        public List<Criterion> getAllCriteria() {
            return criteria;
        }

        public List<Criterion> getCriteria() {
            return criteria;
        }

        protected void addCriterion(String condition) {
            if (condition == null) {
                throw new RuntimeException("Value for condition cannot be null");
            }
            criteria.add(new Criterion(condition));
        }

        protected void addCriterion(String condition, Object value, String property) {
            if (value == null) {
                throw new RuntimeException("Value for " + property + " cannot be null");
            }
            criteria.add(new Criterion(condition, value));
        }

        protected void addCriterion(String condition, Object value1, Object value2, String property) {
            if (value1 == null || value2 == null) {
                throw new RuntimeException("Between values for " + property + " cannot be null");
            }
            criteria.add(new Criterion(condition, value1, value2));
        }
				
        public Criteria andIdIsNull() {
            addCriterion("id is null");
            return (Criteria) this;
        }

        public Criteria andIdIsNotNull() {
            addCriterion("id is not null");
            return (Criteria) this;
        }

        public Criteria andIdEqualTo(Integer value) {
            addCriterion("id =", value, "id");
            return (Criteria) this;
        }

        public Criteria andIdNotEqualTo(Integer value) {
            addCriterion("id <>", value, "id");
            return (Criteria) this;
        }

        public Criteria andIdGreaterThan(Integer value) {
            addCriterion("id >", value, "id");
            return (Criteria) this;
        }

        public Criteria andIdGreaterThanOrEqualTo(Integer value) {
            addCriterion("id >=", value, "id");
            return (Criteria) this;
        }

        public Criteria andIdLessThan(Integer value) {
            addCriterion("id <", value, "id");
            return (Criteria) this;
        }

        public Criteria andIdLessThanOrEqualTo(Integer value) {
            addCriterion("id <=", value, "id");
            return (Criteria) this;
        }

        public Criteria andIdLike(Integer value) {
            addCriterion("id like", value, "id");
            return (Criteria) this;
        }

        public Criteria andIdNotLike(Integer value) {
            addCriterion("id not like", value, "id");
            return (Criteria) this;
        }

        public Criteria andIdIn(List<Integer> values) {
            addCriterion("id in", values, "id");
            return (Criteria) this;
        }

        public Criteria andIdNotIn(List<Integer> values) {
            addCriterion("id not in", values, "id");
            return (Criteria) this;
        }

        public Criteria andIdBetween(Integer value1, Integer value2) {
            addCriterion("id between", value1, value2, "id");
            return (Criteria) this;
        }

        public Criteria andIdNotBetween(Integer value1, Integer value2) {
            addCriterion("id not between", value1, value2, "id");
            return (Criteria) this;
        }

        public Criteria andGuidIsNull() {
            addCriterion("GUID is null");
            return (Criteria) this;
        }

        public Criteria andGuidIsNotNull() {
            addCriterion("GUID is not null");
            return (Criteria) this;
        }

        public Criteria andGuidEqualTo(String value) {
            addCriterion("GUID =", value, "GUID");
            return (Criteria) this;
        }

        public Criteria andGuidNotEqualTo(String value) {
            addCriterion("GUID <>", value, "GUID");
            return (Criteria) this;
        }

        public Criteria andGuidGreaterThan(String value) {
            addCriterion("GUID >", value, "GUID");
            return (Criteria) this;
        }

        public Criteria andGuidGreaterThanOrEqualTo(String value) {
            addCriterion("GUID >=", value, "GUID");
            return (Criteria) this;
        }

        public Criteria andGuidLessThan(String value) {
            addCriterion("GUID <", value, "GUID");
            return (Criteria) this;
        }

        public Criteria andGuidLessThanOrEqualTo(String value) {
            addCriterion("GUID <=", value, "GUID");
            return (Criteria) this;
        }

        public Criteria andGuidLike(String value) {
            addCriterion("GUID like", value, "GUID");
            return (Criteria) this;
        }

        public Criteria andGuidNotLike(String value) {
            addCriterion("GUID not like", value, "GUID");
            return (Criteria) this;
        }

        public Criteria andGuidIn(List<String> values) {
            addCriterion("GUID in", values, "GUID");
            return (Criteria) this;
        }

        public Criteria andGuidNotIn(List<String> values) {
            addCriterion("GUID not in", values, "GUID");
            return (Criteria) this;
        }

        public Criteria andGuidBetween(String value1, String value2) {
            addCriterion("GUID between", value1, value2, "GUID");
            return (Criteria) this;
        }

        public Criteria andGuidNotBetween(String value1, String value2) {
            addCriterion("GUID not between", value1, value2, "GUID");
            return (Criteria) this;
        }
        
        		
        public Criteria andParentdiridIsNull() {
            addCriterion("parentdirid is null");
            return (Criteria) this;
        }

        public Criteria andParentdiridIsNotNull() {
            addCriterion("parentdirid is not null");
            return (Criteria) this;
        }

        public Criteria andParentdiridEqualTo(Integer value) {
            addCriterion("parentdirid =", value, "parentdirid");
            return (Criteria) this;
        }

        public Criteria andParentdiridNotEqualTo(Integer value) {
            addCriterion("parentdirid <>", value, "parentdirid");
            return (Criteria) this;
        }

        public Criteria andParentdiridGreaterThan(Integer value) {
            addCriterion("parentdirid >", value, "parentdirid");
            return (Criteria) this;
        }

        public Criteria andParentdiridGreaterThanOrEqualTo(Integer value) {
            addCriterion("parentdirid >=", value, "parentdirid");
            return (Criteria) this;
        }

        public Criteria andParentdiridLessThan(Integer value) {
            addCriterion("parentdirid <", value, "parentdirid");
            return (Criteria) this;
        }

        public Criteria andParentdiridLessThanOrEqualTo(Integer value) {
            addCriterion("parentdirid <=", value, "parentdirid");
            return (Criteria) this;
        }

        public Criteria andParentdiridLike(Integer value) {
            addCriterion("parentdirid like", value, "parentdirid");
            return (Criteria) this;
        }

        public Criteria andParentdiridNotLike(Integer value) {
            addCriterion("parentdirid not like", value, "parentdirid");
            return (Criteria) this;
        }

        public Criteria andParentdiridIn(List<Integer> values) {
            addCriterion("parentdirid in", values, "parentdirid");
            return (Criteria) this;
        }

        public Criteria andParentdiridNotIn(List<Integer> values) {
            addCriterion("parentdirid not in", values, "parentdirid");
            return (Criteria) this;
        }

        public Criteria andParentdiridBetween(Integer value1, Integer value2) {
            addCriterion("parentdirid between", value1, value2, "parentdirid");
            return (Criteria) this;
        }

        public Criteria andParentdiridNotBetween(Integer value1, Integer value2) {
            addCriterion("parentdirid not between", value1, value2, "parentdirid");
            return (Criteria) this;
        }

        public Criteria andParentdirguidIsNull() {
            addCriterion("ParentDirGUID is null");
            return (Criteria) this;
        }

        public Criteria andParentdirguidIsNotNull() {
            addCriterion("ParentDirGUID is not null");
            return (Criteria) this;
        }

        public Criteria andParentdirguidEqualTo(String value) {
            addCriterion("ParentDirGUID =", value, "ParentDirGUID");
            return (Criteria) this;
        }

        public Criteria andParentdirguidNotEqualTo(String value) {
            addCriterion("ParentDirGUID <>", value, "ParentDirGUID");
            return (Criteria) this;
        }

        public Criteria andParentdirguidGreaterThan(String value) {
            addCriterion("ParentDirGUID >", value, "ParentDirGUID");
            return (Criteria) this;
        }

        public Criteria andParentdirguidGreaterThanOrEqualTo(String value) {
            addCriterion("ParentDirGUID >=", value, "ParentDirGUID");
            return (Criteria) this;
        }

        public Criteria andParentdirguidLessThan(String value) {
            addCriterion("ParentDirGUID <", value, "ParentDirGUID");
            return (Criteria) this;
        }

        public Criteria andParentdirguidLessThanOrEqualTo(String value) {
            addCriterion("ParentDirGUID <=", value, "ParentDirGUID");
            return (Criteria) this;
        }

        public Criteria andParentdirguidLike(String value) {
            addCriterion("ParentDirGUID like", value, "ParentDirGUID");
            return (Criteria) this;
        }

        public Criteria andParentdirguidNotLike(String value) {
            addCriterion("ParentDirGUID not like", value, "ParentDirGUID");
            return (Criteria) this;
        }

        public Criteria andParentdirguidIn(List<String> values) {
            addCriterion("ParentDirGUID in", values, "ParentDirGUID");
            return (Criteria) this;
        }

        public Criteria andParentdirguidNotIn(List<String> values) {
            addCriterion("ParentDirGUID not in", values, "ParentDirGUID");
            return (Criteria) this;
        }

        public Criteria andParentdirguidBetween(String value1, String value2) {
            addCriterion("ParentDirGUID between", value1, value2, "ParentDirGUID");
            return (Criteria) this;
        }

        public Criteria andParentdirguidNotBetween(String value1, String value2) {
            addCriterion("ParentDirGUID not between", value1, value2, "ParentDirGUID");
            return (Criteria) this;
        }
        		
        public Criteria andDeployfilenameIsNull() {
            addCriterion("deployfilename is null");
            return (Criteria) this;
        }

        public Criteria andDeployfilenameIsNotNull() {
            addCriterion("deployfilename is not null");
            return (Criteria) this;
        }

        public Criteria andDeployfilenameEqualTo(String value) {
            addCriterion("deployfilename =", value, "deployfilename");
            return (Criteria) this;
        }

        public Criteria andDeployfilenameNotEqualTo(String value) {
            addCriterion("deployfilename <>", value, "deployfilename");
            return (Criteria) this;
        }

        public Criteria andDeployfilenameGreaterThan(String value) {
            addCriterion("deployfilename >", value, "deployfilename");
            return (Criteria) this;
        }

        public Criteria andDeployfilenameGreaterThanOrEqualTo(String value) {
            addCriterion("deployfilename >=", value, "deployfilename");
            return (Criteria) this;
        }

        public Criteria andDeployfilenameLessThan(String value) {
            addCriterion("deployfilename <", value, "deployfilename");
            return (Criteria) this;
        }

        public Criteria andDeployfilenameLessThanOrEqualTo(String value) {
            addCriterion("deployfilename <=", value, "deployfilename");
            return (Criteria) this;
        }

        public Criteria andDeployfilenameLike(String value) {
            addCriterion("deployfilename like", value, "deployfilename");
            return (Criteria) this;
        }

        public Criteria andDeployfilenameNotLike(String value) {
            addCriterion("deployfilename not like", value, "deployfilename");
            return (Criteria) this;
        }

        public Criteria andDeployfilenameIn(List<String> values) {
            addCriterion("deployfilename in", values, "deployfilename");
            return (Criteria) this;
        }

        public Criteria andDeployfilenameNotIn(List<String> values) {
            addCriterion("deployfilename not in", values, "deployfilename");
            return (Criteria) this;
        }

        public Criteria andDeployfilenameBetween(String value1, String value2) {
            addCriterion("deployfilename between", value1, value2, "deployfilename");
            return (Criteria) this;
        }

        public Criteria andDeployfilenameNotBetween(String value1, String value2) {
            addCriterion("deployfilename not between", value1, value2, "deployfilename");
            return (Criteria) this;
        }
        
        		
        public Criteria andFormatversionIsNull() {
            addCriterion("formatversion is null");
            return (Criteria) this;
        }

        public Criteria andFormatversionIsNotNull() {
            addCriterion("formatversion is not null");
            return (Criteria) this;
        }

        public Criteria andFormatversionEqualTo(String value) {
            addCriterion("formatversion =", value, "formatversion");
            return (Criteria) this;
        }

        public Criteria andFormatversionNotEqualTo(String value) {
            addCriterion("formatversion <>", value, "formatversion");
            return (Criteria) this;
        }

        public Criteria andFormatversionGreaterThan(String value) {
            addCriterion("formatversion >", value, "formatversion");
            return (Criteria) this;
        }

        public Criteria andFormatversionGreaterThanOrEqualTo(String value) {
            addCriterion("formatversion >=", value, "formatversion");
            return (Criteria) this;
        }

        public Criteria andFormatversionLessThan(String value) {
            addCriterion("formatversion <", value, "formatversion");
            return (Criteria) this;
        }

        public Criteria andFormatversionLessThanOrEqualTo(String value) {
            addCriterion("formatversion <=", value, "formatversion");
            return (Criteria) this;
        }

        public Criteria andFormatversionLike(String value) {
            addCriterion("formatversion like", value, "formatversion");
            return (Criteria) this;
        }

        public Criteria andFormatversionNotLike(String value) {
            addCriterion("formatversion not like", value, "formatversion");
            return (Criteria) this;
        }

        public Criteria andFormatversionIn(List<String> values) {
            addCriterion("formatversion in", values, "formatversion");
            return (Criteria) this;
        }

        public Criteria andFormatversionNotIn(List<String> values) {
            addCriterion("formatversion not in", values, "formatversion");
            return (Criteria) this;
        }

        public Criteria andFormatversionBetween(String value1, String value2) {
            addCriterion("formatversion between", value1, value2, "formatversion");
            return (Criteria) this;
        }

        public Criteria andFormatversionNotBetween(String value1, String value2) {
            addCriterion("formatversion not between", value1, value2, "formatversion");
            return (Criteria) this;
        }
        
        		
        public Criteria andValidfromIsNull() {
            addCriterion("validfrom is null");
            return (Criteria) this;
        }

        public Criteria andValidfromIsNotNull() {
            addCriterion("validfrom is not null");
            return (Criteria) this;
        }

        public Criteria andValidfromEqualTo(String value) {
            addCriterion("validfrom =", value, "validfrom");
            return (Criteria) this;
        }

        public Criteria andValidfromNotEqualTo(String value) {
            addCriterion("validfrom <>", value, "validfrom");
            return (Criteria) this;
        }

        public Criteria andValidfromGreaterThan(String value) {
            addCriterion("validfrom >", value, "validfrom");
            return (Criteria) this;
        }

        public Criteria andValidfromGreaterThanOrEqualTo(String value) {
            addCriterion("validfrom >=", value, "validfrom");
            return (Criteria) this;
        }

        public Criteria andValidfromLessThan(String value) {
            addCriterion("validfrom <", value, "validfrom");
            return (Criteria) this;
        }

        public Criteria andValidfromLessThanOrEqualTo(String value) {
            addCriterion("validfrom <=", value, "validfrom");
            return (Criteria) this;
        }

        public Criteria andValidfromLike(String value) {
            addCriterion("validfrom like", value, "validfrom");
            return (Criteria) this;
        }

        public Criteria andValidfromNotLike(String value) {
            addCriterion("validfrom not like", value, "validfrom");
            return (Criteria) this;
        }

        public Criteria andValidfromIn(List<String> values) {
            addCriterion("validfrom in", values, "validfrom");
            return (Criteria) this;
        }

        public Criteria andValidfromNotIn(List<String> values) {
            addCriterion("validfrom not in", values, "validfrom");
            return (Criteria) this;
        }

        public Criteria andValidfromBetween(String value1, String value2) {
            addCriterion("validfrom between", value1, value2, "validfrom");
            return (Criteria) this;
        }

        public Criteria andValidfromNotBetween(String value1, String value2) {
            addCriterion("validfrom not between", value1, value2, "validfrom");
            return (Criteria) this;
        }
        
        		
        public Criteria andValiduntilIsNull() {
            addCriterion("validuntil is null");
            return (Criteria) this;
        }

        public Criteria andValiduntilIsNotNull() {
            addCriterion("validuntil is not null");
            return (Criteria) this;
        }

        public Criteria andValiduntilEqualTo(String value) {
            addCriterion("validuntil =", value, "validuntil");
            return (Criteria) this;
        }

        public Criteria andValiduntilNotEqualTo(String value) {
            addCriterion("validuntil <>", value, "validuntil");
            return (Criteria) this;
        }

        public Criteria andValiduntilGreaterThan(String value) {
            addCriterion("validuntil >", value, "validuntil");
            return (Criteria) this;
        }

        public Criteria andValiduntilGreaterThanOrEqualTo(String value) {
            addCriterion("validuntil >=", value, "validuntil");
            return (Criteria) this;
        }

        public Criteria andValiduntilLessThan(String value) {
            addCriterion("validuntil <", value, "validuntil");
            return (Criteria) this;
        }

        public Criteria andValiduntilLessThanOrEqualTo(String value) {
            addCriterion("validuntil <=", value, "validuntil");
            return (Criteria) this;
        }

        public Criteria andValiduntilLike(String value) {
            addCriterion("validuntil like", value, "validuntil");
            return (Criteria) this;
        }

        public Criteria andValiduntilNotLike(String value) {
            addCriterion("validuntil not like", value, "validuntil");
            return (Criteria) this;
        }

        public Criteria andValiduntilIn(List<String> values) {
            addCriterion("validuntil in", values, "validuntil");
            return (Criteria) this;
        }

        public Criteria andValiduntilNotIn(List<String> values) {
            addCriterion("validuntil not in", values, "validuntil");
            return (Criteria) this;
        }

        public Criteria andValiduntilBetween(String value1, String value2) {
            addCriterion("validuntil between", value1, value2, "validuntil");
            return (Criteria) this;
        }

        public Criteria andValiduntilNotBetween(String value1, String value2) {
            addCriterion("validuntil not between", value1, value2, "validuntil");
            return (Criteria) this;
        }
        
        		
        public Criteria andAllnameIsNull() {
            addCriterion("allname is null");
            return (Criteria) this;
        }

        public Criteria andAllnameIsNotNull() {
            addCriterion("allname is not null");
            return (Criteria) this;
        }

        public Criteria andAllnameEqualTo(String value) {
            addCriterion("allname =", value, "allname");
            return (Criteria) this;
        }

        public Criteria andAllnameNotEqualTo(String value) {
            addCriterion("allname <>", value, "allname");
            return (Criteria) this;
        }

        public Criteria andAllnameGreaterThan(String value) {
            addCriterion("allname >", value, "allname");
            return (Criteria) this;
        }

        public Criteria andAllnameGreaterThanOrEqualTo(String value) {
            addCriterion("allname >=", value, "allname");
            return (Criteria) this;
        }

        public Criteria andAllnameLessThan(String value) {
            addCriterion("allname <", value, "allname");
            return (Criteria) this;
        }

        public Criteria andAllnameLessThanOrEqualTo(String value) {
            addCriterion("allname <=", value, "allname");
            return (Criteria) this;
        }

        public Criteria andAllnameLike(String value) {
            addCriterion("allname like", value, "allname");
            return (Criteria) this;
        }

        public Criteria andAllnameNotLike(String value) {
            addCriterion("allname not like", value, "allname");
            return (Criteria) this;
        }

        public Criteria andAllnameIn(List<String> values) {
            addCriterion("allname in", values, "allname");
            return (Criteria) this;
        }

        public Criteria andAllnameNotIn(List<String> values) {
            addCriterion("allname not in", values, "allname");
            return (Criteria) this;
        }

        public Criteria andAllnameBetween(String value1, String value2) {
            addCriterion("allname between", value1, value2, "allname");
            return (Criteria) this;
        }

        public Criteria andAllnameNotBetween(String value1, String value2) {
            addCriterion("allname not between", value1, value2, "allname");
            return (Criteria) this;
        }
        
        		
        public Criteria andCommentsIsNull() {
            addCriterion("comments is null");
            return (Criteria) this;
        }

        public Criteria andCommentsIsNotNull() {
            addCriterion("comments is not null");
            return (Criteria) this;
        }

        public Criteria andCommentsEqualTo(String value) {
            addCriterion("comments =", value, "comments");
            return (Criteria) this;
        }

        public Criteria andCommentsNotEqualTo(String value) {
            addCriterion("comments <>", value, "comments");
            return (Criteria) this;
        }

        public Criteria andCommentsGreaterThan(String value) {
            addCriterion("comments >", value, "comments");
            return (Criteria) this;
        }

        public Criteria andCommentsGreaterThanOrEqualTo(String value) {
            addCriterion("comments >=", value, "comments");
            return (Criteria) this;
        }

        public Criteria andCommentsLessThan(String value) {
            addCriterion("comments <", value, "comments");
            return (Criteria) this;
        }

        public Criteria andCommentsLessThanOrEqualTo(String value) {
            addCriterion("comments <=", value, "comments");
            return (Criteria) this;
        }

        public Criteria andCommentsLike(String value) {
            addCriterion("comments like", value, "comments");
            return (Criteria) this;
        }

        public Criteria andCommentsNotLike(String value) {
            addCriterion("comments not like", value, "comments");
            return (Criteria) this;
        }

        public Criteria andCommentsIn(List<String> values) {
            addCriterion("comments in", values, "comments");
            return (Criteria) this;
        }

        public Criteria andCommentsNotIn(List<String> values) {
            addCriterion("comments not in", values, "comments");
            return (Criteria) this;
        }

        public Criteria andCommentsBetween(String value1, String value2) {
            addCriterion("comments between", value1, value2, "comments");
            return (Criteria) this;
        }

        public Criteria andCommentsNotBetween(String value1, String value2) {
            addCriterion("comments not between", value1, value2, "comments");
            return (Criteria) this;
        }
        
        		
        public Criteria andIsshowIsNull() {
            addCriterion("isshow is null");
            return (Criteria) this;
        }

        public Criteria andIsshowIsNotNull() {
            addCriterion("isshow is not null");
            return (Criteria) this;
        }

        public Criteria andIsshowEqualTo(Integer value) {
            addCriterion("isshow =", value, "isshow");
            return (Criteria) this;
        }

        public Criteria andIsshowNotEqualTo(Integer value) {
            addCriterion("isshow <>", value, "isshow");
            return (Criteria) this;
        }

        public Criteria andIsshowGreaterThan(Integer value) {
            addCriterion("isshow >", value, "isshow");
            return (Criteria) this;
        }

        public Criteria andIsshowGreaterThanOrEqualTo(Integer value) {
            addCriterion("isshow >=", value, "isshow");
            return (Criteria) this;
        }

        public Criteria andIsshowLessThan(Integer value) {
            addCriterion("isshow <", value, "isshow");
            return (Criteria) this;
        }

        public Criteria andIsshowLessThanOrEqualTo(Integer value) {
            addCriterion("isshow <=", value, "isshow");
            return (Criteria) this;
        }

        public Criteria andIsshowLike(Integer value) {
            addCriterion("isshow like", value, "isshow");
            return (Criteria) this;
        }

        public Criteria andIsshowNotLike(Integer value) {
            addCriterion("isshow not like", value, "isshow");
            return (Criteria) this;
        }

        public Criteria andIsshowIn(List<Integer> values) {
            addCriterion("isshow in", values, "isshow");
            return (Criteria) this;
        }

        public Criteria andIsshowNotIn(List<Integer> values) {
            addCriterion("isshow not in", values, "isshow");
            return (Criteria) this;
        }

        public Criteria andIsshowBetween(Integer value1, Integer value2) {
            addCriterion("isshow between", value1, value2, "isshow");
            return (Criteria) this;
        }

        public Criteria andIsshowNotBetween(Integer value1, Integer value2) {
            addCriterion("isshow not between", value1, value2, "isshow");
            return (Criteria) this;
        }
        
                
       
    }

    public static class Criteria extends GeneratedCriteria {

        protected Criteria() {
            super();
        }
    }

    public static class Criterion {
        private String condition;

        private Object value;

        private Object secondValue;

        private boolean noValue;

        private boolean singleValue;

        private boolean betweenValue;

        private boolean listValue;

        private String typeHandler;

        public String getCondition() {
            return condition;
        }

        public Object getValue() {
            return value;
        }

        public Object getSecondValue() {
            return secondValue;
        }

        public boolean isNoValue() {
            return noValue;
        }

        public boolean isSingleValue() {
            return singleValue;
        }

        public boolean isBetweenValue() {
            return betweenValue;
        }

        public boolean isListValue() {
            return listValue;
        }

        public String getTypeHandler() {
            return typeHandler;
        }

        protected Criterion(String condition) {
            super();
            this.condition = condition;
            this.typeHandler = null;
            this.noValue = true;
        }

        protected Criterion(String condition, Object value, String typeHandler) {
            super();
            this.condition = condition;
            this.value = value;
            this.typeHandler = typeHandler;
            if (value instanceof List<?>) {
                this.listValue = true;
            } else {
                this.singleValue = true;
            }
        }

        protected Criterion(String condition, Object value) {
            this(condition, value, null);
        }

        protected Criterion(String condition, Object value, Object secondValue, String typeHandler) {
            super();
            this.condition = condition;
            this.value = value;
            this.secondValue = secondValue;
            this.typeHandler = typeHandler;
            this.betweenValue = true;
        }

        protected Criterion(String condition, Object value, Object secondValue) {
            this(condition, value, secondValue, null);
        }

    public void setCondition(String condition) {
        this.condition = condition;
    }

    public void setValue(Object value) {
        this.value = value;
    }

    public void setSecondValue(Object secondValue) {
        this.secondValue = secondValue;
    }

    public void setNoValue(boolean noValue) {
        this.noValue = noValue;
    }

    public void setSingleValue(boolean singleValue) {
        this.singleValue = singleValue;
    }

    public void setBetweenValue(boolean betweenValue) {
        this.betweenValue = betweenValue;
    }

    public void setListValue(boolean listValue) {
        this.listValue = listValue;
    }

    public void setTypeHandler(String typeHandler) {
        this.typeHandler = typeHandler;
    }
    }
}