package com.hsfw.dbmodule.entity.deploy;

import java.util.ArrayList;
import java.util.List;

/**
 * 
 * 
 * @author fuce
 * @email 
 * @date 2019-08-21 11:27:14
 */
public class DbHostedrecordsExample {

    protected String orderByClause;

    protected boolean distinct;

    protected List<Criteria> oredCriteria;

    public DbHostedrecordsExample() {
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

        		
        public Criteria andMemberDbidIsNull() {
            addCriterion("Member_DBID is null");
            return (Criteria) this;
        }

        public Criteria andMemberDbidIsNotNull() {
            addCriterion("Member_DBID is not null");
            return (Criteria) this;
        }

        public Criteria andMemberDbidEqualTo(String value) {
            addCriterion("Member_DBID =", value, "Member_DBID");
            return (Criteria) this;
        }

        public Criteria andMemberDbidNotEqualTo(String value) {
            addCriterion("Member_DBID <>", value, "Member_DBID");
            return (Criteria) this;
        }

        public Criteria andMemberDbidGreaterThan(String value) {
            addCriterion("Member_DBID >", value, "Member_DBID");
            return (Criteria) this;
        }

        public Criteria andMemberDbidGreaterThanOrEqualTo(String value) {
            addCriterion("Member_DBID >=", value, "Member_DBID");
            return (Criteria) this;
        }

        public Criteria andMemberDbidLessThan(String value) {
            addCriterion("Member_DBID <", value, "Member_DBID");
            return (Criteria) this;
        }

        public Criteria andMemberDbidLessThanOrEqualTo(String value) {
            addCriterion("Member_DBID <=", value, "Member_DBID");
            return (Criteria) this;
        }

        public Criteria andMemberDbidLike(String value) {
            addCriterion("Member_DBID like", value, "Member_DBID");
            return (Criteria) this;
        }

        public Criteria andMemberDbidNotLike(String value) {
            addCriterion("Member_DBID not like", value, "Member_DBID");
            return (Criteria) this;
        }

        public Criteria andMemberDbidIn(List<String> values) {
            addCriterion("Member_DBID in", values, "Member_DBID");
            return (Criteria) this;
        }

        public Criteria andMemberDbidNotIn(List<String> values) {
            addCriterion("Member_DBID not in", values, "Member_DBID");
            return (Criteria) this;
        }

        public Criteria andMemberDbidBetween(String value1, String value2) {
            addCriterion("Member_DBID between", value1, value2, "Member_DBID");
            return (Criteria) this;
        }

        public Criteria andMemberDbidNotBetween(String value1, String value2) {
            addCriterion("Member_DBID not between", value1, value2, "Member_DBID");
            return (Criteria) this;
        }

        public Criteria andMemberdbguidIsNull() {
            addCriterion("Member_DBGUID is null");
            return (Criteria) this;
        }

        public Criteria andMemberdbguidIsNotNull() {
            addCriterion("Member_DBGUID is not null");
            return (Criteria) this;
        }

        public Criteria andMemberdbguidEqualTo(String value) {
            addCriterion("Member_DBGUID =", value, "Member_DBGUID");
            return (Criteria) this;
        }

        public Criteria andMemberdbguidNotEqualTo(String value) {
            addCriterion("Member_DBGUID <>", value, "Member_DBGUID");
            return (Criteria) this;
        }

        public Criteria andMemberdbguidGreaterThan(String value) {
            addCriterion("Member_DBGUID >", value, "Member_DBGUID");
            return (Criteria) this;
        }

        public Criteria andMemberdbguidGreaterThanOrEqualTo(String value) {
            addCriterion("Member_DBGUID >=", value, "Member_DBGUID");
            return (Criteria) this;
        }

        public Criteria andMemberdbguidLessThan(String value) {
            addCriterion("Member_DBGUID <", value, "Member_DBGUID");
            return (Criteria) this;
        }

        public Criteria andMemberdbguidLessThanOrEqualTo(String value) {
            addCriterion("Member_DBGUID <=", value, "Member_DBGUID");
            return (Criteria) this;
        }

        public Criteria andMemberdbguidLike(String value) {
            addCriterion("Member_DBGUID like", value, "Member_DBGUID");
            return (Criteria) this;
        }

        public Criteria andMemberdbguidNotLike(String value) {
            addCriterion("Member_DBGUID not like", value, "Member_DBGUID");
            return (Criteria) this;
        }

        public Criteria andMemberdbguidIn(List<String> values) {
            addCriterion("Member_DBGUID in", values, "Member_DBGUID");
            return (Criteria) this;
        }

        public Criteria andMemberdbguidNotIn(List<String> values) {
            addCriterion("Member_DBGUID not in", values, "Member_DBGUID");
            return (Criteria) this;
        }

        public Criteria andMemberdbguidBetween(String value1, String value2) {
            addCriterion("Member_DBGUID between", value1, value2, "Member_DBGUID");
            return (Criteria) this;
        }

        public Criteria andMemberdbguidNotBetween(String value1, String value2) {
            addCriterion("Member_DBGUID not between", value1, value2, "Member_DBGUID");
            return (Criteria) this;
        }

        		
        public Criteria andMemberGuidIsNull() {
            addCriterion("Member_GUID is null");
            return (Criteria) this;
        }

        public Criteria andMemberGuidIsNotNull() {
            addCriterion("Member_GUID is not null");
            return (Criteria) this;
        }

        public Criteria andMemberGuidEqualTo(String value) {
            addCriterion("Member_GUID =", value, "Member_GUID");
            return (Criteria) this;
        }

        public Criteria andMemberGuidNotEqualTo(String value) {
            addCriterion("Member_GUID <>", value, "Member_GUID");
            return (Criteria) this;
        }

        public Criteria andMemberGuidGreaterThan(String value) {
            addCriterion("Member_GUID >", value, "Member_GUID");
            return (Criteria) this;
        }

        public Criteria andMemberGuidGreaterThanOrEqualTo(String value) {
            addCriterion("Member_GUID >=", value, "Member_GUID");
            return (Criteria) this;
        }

        public Criteria andMemberGuidLessThan(String value) {
            addCriterion("Member_GUID <", value, "Member_GUID");
            return (Criteria) this;
        }

        public Criteria andMemberGuidLessThanOrEqualTo(String value) {
            addCriterion("Member_GUID <=", value, "Member_GUID");
            return (Criteria) this;
        }

        public Criteria andMemberGuidLike(String value) {
            addCriterion("Member_GUID like", value, "Member_GUID");
            return (Criteria) this;
        }

        public Criteria andMemberGuidNotLike(String value) {
            addCriterion("Member_GUID not like", value, "Member_GUID");
            return (Criteria) this;
        }

        public Criteria andMemberGuidIn(List<String> values) {
            addCriterion("Member_GUID in", values, "Member_GUID");
            return (Criteria) this;
        }

        public Criteria andMemberGuidNotIn(List<String> values) {
            addCriterion("Member_GUID not in", values, "Member_GUID");
            return (Criteria) this;
        }

        public Criteria andMemberGuidBetween(String value1, String value2) {
            addCriterion("Member_GUID between", value1, value2, "Member_GUID");
            return (Criteria) this;
        }

        public Criteria andMemberGuidNotBetween(String value1, String value2) {
            addCriterion("Member_GUID not between", value1, value2, "Member_GUID");
            return (Criteria) this;
        }
        
        		
        public Criteria andMembertypeIsNull() {
            addCriterion("membertype is null");
            return (Criteria) this;
        }

        public Criteria andMembertypeIsNotNull() {
            addCriterion("membertype is not null");
            return (Criteria) this;
        }

        public Criteria andMembertypeEqualTo(String value) {
            addCriterion("membertype =", value, "membertype");
            return (Criteria) this;
        }

        public Criteria andMembertypeNotEqualTo(String value) {
            addCriterion("membertype <>", value, "membertype");
            return (Criteria) this;
        }

        public Criteria andMembertypeGreaterThan(String value) {
            addCriterion("membertype >", value, "membertype");
            return (Criteria) this;
        }

        public Criteria andMembertypeGreaterThanOrEqualTo(String value) {
            addCriterion("membertype >=", value, "membertype");
            return (Criteria) this;
        }

        public Criteria andMembertypeLessThan(String value) {
            addCriterion("membertype <", value, "membertype");
            return (Criteria) this;
        }

        public Criteria andMembertypeLessThanOrEqualTo(String value) {
            addCriterion("membertype <=", value, "membertype");
            return (Criteria) this;
        }

        public Criteria andMembertypeLike(String value) {
            addCriterion("membertype like", value, "membertype");
            return (Criteria) this;
        }

        public Criteria andMembertypeNotLike(String value) {
            addCriterion("membertype not like", value, "membertype");
            return (Criteria) this;
        }

        public Criteria andMembertypeIn(List<String> values) {
            addCriterion("membertype in", values, "membertype");
            return (Criteria) this;
        }

        public Criteria andMembertypeNotIn(List<String> values) {
            addCriterion("membertype not in", values, "membertype");
            return (Criteria) this;
        }

        public Criteria andMembertypeBetween(String value1, String value2) {
            addCriterion("membertype between", value1, value2, "membertype");
            return (Criteria) this;
        }

        public Criteria andMembertypeNotBetween(String value1, String value2) {
            addCriterion("membertype not between", value1, value2, "membertype");
            return (Criteria) this;
        }
        
        		
        public Criteria andMembernameIsNull() {
            addCriterion("membername is null");
            return (Criteria) this;
        }

        public Criteria andMembernameIsNotNull() {
            addCriterion("membername is not null");
            return (Criteria) this;
        }

        public Criteria andMembernameEqualTo(String value) {
            addCriterion("membername =", value, "membername");
            return (Criteria) this;
        }

        public Criteria andMembernameNotEqualTo(String value) {
            addCriterion("membername <>", value, "membername");
            return (Criteria) this;
        }

        public Criteria andMembernameGreaterThan(String value) {
            addCriterion("membername >", value, "membername");
            return (Criteria) this;
        }

        public Criteria andMembernameGreaterThanOrEqualTo(String value) {
            addCriterion("membername >=", value, "membername");
            return (Criteria) this;
        }

        public Criteria andMembernameLessThan(String value) {
            addCriterion("membername <", value, "membername");
            return (Criteria) this;
        }

        public Criteria andMembernameLessThanOrEqualTo(String value) {
            addCriterion("membername <=", value, "membername");
            return (Criteria) this;
        }

        public Criteria andMembernameLike(String value) {
            addCriterion("membername like", value, "membername");
            return (Criteria) this;
        }

        public Criteria andMembernameNotLike(String value) {
            addCriterion("membername not like", value, "membername");
            return (Criteria) this;
        }

        public Criteria andMembernameIn(List<String> values) {
            addCriterion("membername in", values, "membername");
            return (Criteria) this;
        }

        public Criteria andMembernameNotIn(List<String> values) {
            addCriterion("membername not in", values, "membername");
            return (Criteria) this;
        }

        public Criteria andMembernameBetween(String value1, String value2) {
            addCriterion("membername between", value1, value2, "membername");
            return (Criteria) this;
        }

        public Criteria andMembernameNotBetween(String value1, String value2) {
            addCriterion("membername not between", value1, value2, "membername");
            return (Criteria) this;
        }
        
        		
        public Criteria andParentgroupnameIsNull() {
            addCriterion("parentgroupname is null");
            return (Criteria) this;
        }

        public Criteria andParentgroupnameIsNotNull() {
            addCriterion("parentgroupname is not null");
            return (Criteria) this;
        }

        public Criteria andParentgroupnameEqualTo(String value) {
            addCriterion("parentgroupname =", value, "parentgroupname");
            return (Criteria) this;
        }

        public Criteria andParentgroupnameNotEqualTo(String value) {
            addCriterion("parentgroupname <>", value, "parentgroupname");
            return (Criteria) this;
        }

        public Criteria andParentgroupnameGreaterThan(String value) {
            addCriterion("parentgroupname >", value, "parentgroupname");
            return (Criteria) this;
        }

        public Criteria andParentgroupnameGreaterThanOrEqualTo(String value) {
            addCriterion("parentgroupname >=", value, "parentgroupname");
            return (Criteria) this;
        }

        public Criteria andParentgroupnameLessThan(String value) {
            addCriterion("parentgroupname <", value, "parentgroupname");
            return (Criteria) this;
        }

        public Criteria andParentgroupnameLessThanOrEqualTo(String value) {
            addCriterion("parentgroupname <=", value, "parentgroupname");
            return (Criteria) this;
        }

        public Criteria andParentgroupnameLike(String value) {
            addCriterion("parentgroupname like", value, "parentgroupname");
            return (Criteria) this;
        }

        public Criteria andParentgroupnameNotLike(String value) {
            addCriterion("parentgroupname not like", value, "parentgroupname");
            return (Criteria) this;
        }

        public Criteria andParentgroupnameIn(List<String> values) {
            addCriterion("parentgroupname in", values, "parentgroupname");
            return (Criteria) this;
        }

        public Criteria andParentgroupnameNotIn(List<String> values) {
            addCriterion("parentgroupname not in", values, "parentgroupname");
            return (Criteria) this;
        }

        public Criteria andParentgroupnameBetween(String value1, String value2) {
            addCriterion("parentgroupname between", value1, value2, "parentgroupname");
            return (Criteria) this;
        }

        public Criteria andParentgroupnameNotBetween(String value1, String value2) {
            addCriterion("parentgroupname not between", value1, value2, "parentgroupname");
            return (Criteria) this;
        }
        
        		
        public Criteria andLongitudeIsNull() {
            addCriterion("longitude is null");
            return (Criteria) this;
        }

        public Criteria andLongitudeIsNotNull() {
            addCriterion("longitude is not null");
            return (Criteria) this;
        }

        public Criteria andLongitudeEqualTo(String value) {
            addCriterion("longitude =", value, "longitude");
            return (Criteria) this;
        }

        public Criteria andLongitudeNotEqualTo(String value) {
            addCriterion("longitude <>", value, "longitude");
            return (Criteria) this;
        }

        public Criteria andLongitudeGreaterThan(String value) {
            addCriterion("longitude >", value, "longitude");
            return (Criteria) this;
        }

        public Criteria andLongitudeGreaterThanOrEqualTo(String value) {
            addCriterion("longitude >=", value, "longitude");
            return (Criteria) this;
        }

        public Criteria andLongitudeLessThan(String value) {
            addCriterion("longitude <", value, "longitude");
            return (Criteria) this;
        }

        public Criteria andLongitudeLessThanOrEqualTo(String value) {
            addCriterion("longitude <=", value, "longitude");
            return (Criteria) this;
        }

        public Criteria andLongitudeLike(String value) {
            addCriterion("longitude like", value, "longitude");
            return (Criteria) this;
        }

        public Criteria andLongitudeNotLike(String value) {
            addCriterion("longitude not like", value, "longitude");
            return (Criteria) this;
        }

        public Criteria andLongitudeIn(List<String> values) {
            addCriterion("longitude in", values, "longitude");
            return (Criteria) this;
        }

        public Criteria andLongitudeNotIn(List<String> values) {
            addCriterion("longitude not in", values, "longitude");
            return (Criteria) this;
        }

        public Criteria andLongitudeBetween(String value1, String value2) {
            addCriterion("longitude between", value1, value2, "longitude");
            return (Criteria) this;
        }

        public Criteria andLongitudeNotBetween(String value1, String value2) {
            addCriterion("longitude not between", value1, value2, "longitude");
            return (Criteria) this;
        }
        
        		
        public Criteria andLatitudeIsNull() {
            addCriterion("latitude is null");
            return (Criteria) this;
        }

        public Criteria andLatitudeIsNotNull() {
            addCriterion("latitude is not null");
            return (Criteria) this;
        }

        public Criteria andLatitudeEqualTo(String value) {
            addCriterion("latitude =", value, "latitude");
            return (Criteria) this;
        }

        public Criteria andLatitudeNotEqualTo(String value) {
            addCriterion("latitude <>", value, "latitude");
            return (Criteria) this;
        }

        public Criteria andLatitudeGreaterThan(String value) {
            addCriterion("latitude >", value, "latitude");
            return (Criteria) this;
        }

        public Criteria andLatitudeGreaterThanOrEqualTo(String value) {
            addCriterion("latitude >=", value, "latitude");
            return (Criteria) this;
        }

        public Criteria andLatitudeLessThan(String value) {
            addCriterion("latitude <", value, "latitude");
            return (Criteria) this;
        }

        public Criteria andLatitudeLessThanOrEqualTo(String value) {
            addCriterion("latitude <=", value, "latitude");
            return (Criteria) this;
        }

        public Criteria andLatitudeLike(String value) {
            addCriterion("latitude like", value, "latitude");
            return (Criteria) this;
        }

        public Criteria andLatitudeNotLike(String value) {
            addCriterion("latitude not like", value, "latitude");
            return (Criteria) this;
        }

        public Criteria andLatitudeIn(List<String> values) {
            addCriterion("latitude in", values, "latitude");
            return (Criteria) this;
        }

        public Criteria andLatitudeNotIn(List<String> values) {
            addCriterion("latitude not in", values, "latitude");
            return (Criteria) this;
        }

        public Criteria andLatitudeBetween(String value1, String value2) {
            addCriterion("latitude between", value1, value2, "latitude");
            return (Criteria) this;
        }

        public Criteria andLatitudeNotBetween(String value1, String value2) {
            addCriterion("latitude not between", value1, value2, "latitude");
            return (Criteria) this;
        }
        
        		
        public Criteria andAltitudeIsNull() {
            addCriterion("altitude is null");
            return (Criteria) this;
        }

        public Criteria andAltitudeIsNotNull() {
            addCriterion("altitude is not null");
            return (Criteria) this;
        }

        public Criteria andAltitudeEqualTo(String value) {
            addCriterion("altitude =", value, "altitude");
            return (Criteria) this;
        }

        public Criteria andAltitudeNotEqualTo(String value) {
            addCriterion("altitude <>", value, "altitude");
            return (Criteria) this;
        }

        public Criteria andAltitudeGreaterThan(String value) {
            addCriterion("altitude >", value, "altitude");
            return (Criteria) this;
        }

        public Criteria andAltitudeGreaterThanOrEqualTo(String value) {
            addCriterion("altitude >=", value, "altitude");
            return (Criteria) this;
        }

        public Criteria andAltitudeLessThan(String value) {
            addCriterion("altitude <", value, "altitude");
            return (Criteria) this;
        }

        public Criteria andAltitudeLessThanOrEqualTo(String value) {
            addCriterion("altitude <=", value, "altitude");
            return (Criteria) this;
        }

        public Criteria andAltitudeLike(String value) {
            addCriterion("altitude like", value, "altitude");
            return (Criteria) this;
        }

        public Criteria andAltitudeNotLike(String value) {
            addCriterion("altitude not like", value, "altitude");
            return (Criteria) this;
        }

        public Criteria andAltitudeIn(List<String> values) {
            addCriterion("altitude in", values, "altitude");
            return (Criteria) this;
        }

        public Criteria andAltitudeNotIn(List<String> values) {
            addCriterion("altitude not in", values, "altitude");
            return (Criteria) this;
        }

        public Criteria andAltitudeBetween(String value1, String value2) {
            addCriterion("altitude between", value1, value2, "altitude");
            return (Criteria) this;
        }

        public Criteria andAltitudeNotBetween(String value1, String value2) {
            addCriterion("altitude not between", value1, value2, "altitude");
            return (Criteria) this;
        }
        
        		
        public Criteria andLoadoutidIsNull() {
            addCriterion("loadoutid is null");
            return (Criteria) this;
        }

        public Criteria andLoadoutidIsNotNull() {
            addCriterion("loadoutid is not null");
            return (Criteria) this;
        }

        public Criteria andLoadoutidEqualTo(String value) {
            addCriterion("loadoutid =", value, "loadoutid");
            return (Criteria) this;
        }

        public Criteria andLoadoutidNotEqualTo(String value) {
            addCriterion("loadoutid <>", value, "loadoutid");
            return (Criteria) this;
        }

        public Criteria andLoadoutidGreaterThan(String value) {
            addCriterion("loadoutid >", value, "loadoutid");
            return (Criteria) this;
        }

        public Criteria andLoadoutidGreaterThanOrEqualTo(String value) {
            addCriterion("loadoutid >=", value, "loadoutid");
            return (Criteria) this;
        }

        public Criteria andLoadoutidLessThan(String value) {
            addCriterion("loadoutid <", value, "loadoutid");
            return (Criteria) this;
        }

        public Criteria andLoadoutidLessThanOrEqualTo(String value) {
            addCriterion("loadoutid <=", value, "loadoutid");
            return (Criteria) this;
        }

        public Criteria andLoadoutidLike(String value) {
            addCriterion("loadoutid like", value, "loadoutid");
            return (Criteria) this;
        }

        public Criteria andLoadoutidNotLike(String value) {
            addCriterion("loadoutid not like", value, "loadoutid");
            return (Criteria) this;
        }

        public Criteria andLoadoutidIn(List<String> values) {
            addCriterion("loadoutid in", values, "loadoutid");
            return (Criteria) this;
        }

        public Criteria andLoadoutidNotIn(List<String> values) {
            addCriterion("loadoutid not in", values, "loadoutid");
            return (Criteria) this;
        }

        public Criteria andLoadoutidBetween(String value1, String value2) {
            addCriterion("loadoutid between", value1, value2, "loadoutid");
            return (Criteria) this;
        }

        public Criteria andLoadoutidNotBetween(String value1, String value2) {
            addCriterion("loadoutid not between", value1, value2, "loadoutid");
            return (Criteria) this;
        }

        public Criteria andLoadoutGuidIsNull() {
            addCriterion("LoadoutGUID is null");
            return (Criteria) this;
        }

        public Criteria andLoadoutGuidIsNotNull() {
            addCriterion("LoadoutGUID is not null");
            return (Criteria) this;
        }

        public Criteria andLoadoutGuidEqualTo(String value) {
            addCriterion("LoadoutGUID =", value, "LoadoutGUID");
            return (Criteria) this;
        }

        public Criteria andLoadoutGuidNotEqualTo(String value) {
            addCriterion("LoadoutGUID <>", value, "LoadoutGUID");
            return (Criteria) this;
        }

        public Criteria andLoadoutGuidGreaterThan(String value) {
            addCriterion("LoadoutGUID >", value, "LoadoutGUID");
            return (Criteria) this;
        }

        public Criteria andLoadoutGuidGreaterThanOrEqualTo(String value) {
            addCriterion("LoadoutGUID >=", value, "LoadoutGUID");
            return (Criteria) this;
        }

        public Criteria andLoadoutGuidLessThan(String value) {
            addCriterion("LoadoutGUID <", value, "LoadoutGUID");
            return (Criteria) this;
        }

        public Criteria andLoadoutGuidLessThanOrEqualTo(String value) {
            addCriterion("LoadoutGUID <=", value, "LoadoutGUID");
            return (Criteria) this;
        }

        public Criteria andLoadoutGuidLike(String value) {
            addCriterion("LoadoutGUID like", value, "LoadoutGUID");
            return (Criteria) this;
        }

        public Criteria andLoadoutGuidNotLike(String value) {
            addCriterion("LoadoutGUID not like", value, "LoadoutGUID");
            return (Criteria) this;
        }

        public Criteria andLoadoutGuidIn(List<String> values) {
            addCriterion("LoadoutGUID in", values, "LoadoutGUID");
            return (Criteria) this;
        }

        public Criteria andLoadoutGuidNotIn(List<String> values) {
            addCriterion("LoadoutGUID not in", values, "LoadoutGUID");
            return (Criteria) this;
        }

        public Criteria andLoadoutGuidBetween(String value1, String value2) {
            addCriterion("LoadoutGUID between", value1, value2, "LoadoutGUID");
            return (Criteria) this;
        }

        public Criteria andLoadoutGuidNotBetween(String value1, String value2) {
            addCriterion("LoadoutGUID not between", value1, value2, "LoadoutGUID");
            return (Criteria) this;
        }

        public Criteria andOrientationIsNull() {
            addCriterion("orientation is null");
            return (Criteria) this;
        }

        public Criteria andOrientationIsNotNull() {
            addCriterion("orientation is not null");
            return (Criteria) this;
        }

        public Criteria andOrientationEqualTo(String value) {
            addCriterion("orientation =", value, "orientation");
            return (Criteria) this;
        }

        public Criteria andOrientationNotEqualTo(String value) {
            addCriterion("orientation <>", value, "orientation");
            return (Criteria) this;
        }

        public Criteria andOrientationGreaterThan(String value) {
            addCriterion("orientation >", value, "orientation");
            return (Criteria) this;
        }

        public Criteria andOrientationGreaterThanOrEqualTo(String value) {
            addCriterion("orientation >=", value, "orientation");
            return (Criteria) this;
        }

        public Criteria andOrientationLessThan(String value) {
            addCriterion("orientation <", value, "orientation");
            return (Criteria) this;
        }

        public Criteria andOrientationLessThanOrEqualTo(String value) {
            addCriterion("orientation <=", value, "orientation");
            return (Criteria) this;
        }

        public Criteria andOrientationLike(String value) {
            addCriterion("orientation like", value, "orientation");
            return (Criteria) this;
        }

        public Criteria andOrientationNotLike(String value) {
            addCriterion("orientation not like", value, "orientation");
            return (Criteria) this;
        }

        public Criteria andOrientationIn(List<String> values) {
            addCriterion("orientation in", values, "orientation");
            return (Criteria) this;
        }

        public Criteria andOrientationNotIn(List<String> values) {
            addCriterion("orientation not in", values, "orientation");
            return (Criteria) this;
        }

        public Criteria andOrientationBetween(String value1, String value2) {
            addCriterion("orientation between", value1, value2, "orientation");
            return (Criteria) this;
        }

        public Criteria andOrientationNotBetween(String value1, String value2) {
            addCriterion("orientation not between", value1, value2, "orientation");
            return (Criteria) this;
        }
        
        		
        public Criteria andParentidIsNull() {
            addCriterion("parentid is null");
            return (Criteria) this;
        }

        public Criteria andParentidIsNotNull() {
            addCriterion("parentid is not null");
            return (Criteria) this;
        }

        public Criteria andParentidEqualTo(Integer value) {
            addCriterion("parentid =", value, "parentid");
            return (Criteria) this;
        }

        public Criteria andParentidNotEqualTo(Integer value) {
            addCriterion("parentid <>", value, "parentid");
            return (Criteria) this;
        }

        public Criteria andParentidGreaterThan(Integer value) {
            addCriterion("parentid >", value, "parentid");
            return (Criteria) this;
        }

        public Criteria andParentidGreaterThanOrEqualTo(Integer value) {
            addCriterion("parentid >=", value, "parentid");
            return (Criteria) this;
        }

        public Criteria andParentidLessThan(Integer value) {
            addCriterion("parentid <", value, "parentid");
            return (Criteria) this;
        }

        public Criteria andParentidLessThanOrEqualTo(Integer value) {
            addCriterion("parentid <=", value, "parentid");
            return (Criteria) this;
        }

        public Criteria andParentidLike(Integer value) {
            addCriterion("parentid like", value, "parentid");
            return (Criteria) this;
        }

        public Criteria andParentidNotLike(Integer value) {
            addCriterion("parentid not like", value, "parentid");
            return (Criteria) this;
        }

        public Criteria andParentidIn(List<Integer> values) {
            addCriterion("parentid in", values, "parentid");
            return (Criteria) this;
        }

        public Criteria andParentidNotIn(List<Integer> values) {
            addCriterion("parentid not in", values, "parentid");
            return (Criteria) this;
        }

        public Criteria andParentidBetween(Integer value1, Integer value2) {
            addCriterion("parentid between", value1, value2, "parentid");
            return (Criteria) this;
        }

        public Criteria andParentidNotBetween(Integer value1, Integer value2) {
            addCriterion("parentid not between", value1, value2, "parentid");
            return (Criteria) this;
        }

        public Criteria andParentguidIsNull() {
            addCriterion("ParentGUID is null");
            return (Criteria) this;
        }

        public Criteria andParentguidIsNotNull() {
            addCriterion("ParentGUID is not null");
            return (Criteria) this;
        }

        public Criteria andParentguidEqualTo(String value) {
            addCriterion("ParentGUID =", value, "ParentGUID");
            return (Criteria) this;
        }

        public Criteria andParentguidNotEqualTo(String value) {
            addCriterion("ParentGUID <>", value, "ParentGUID");
            return (Criteria) this;
        }

        public Criteria andParentguidGreaterThan(String value) {
            addCriterion("ParentGUID >", value, "ParentGUID");
            return (Criteria) this;
        }

        public Criteria andParentguidGreaterThanOrEqualTo(String value) {
            addCriterion("ParentGUID >=", value, "ParentGUID");
            return (Criteria) this;
        }

        public Criteria andParentguidLessThan(String value) {
            addCriterion("ParentGUID <", value, "ParentGUID");
            return (Criteria) this;
        }

        public Criteria andParentguidLessThanOrEqualTo(String value) {
            addCriterion("ParentGUID <=", value, "ParentGUID");
            return (Criteria) this;
        }

        public Criteria andParentguidLike(String value) {
            addCriterion("ParentGUID like", value, "ParentGUID");
            return (Criteria) this;
        }

        public Criteria andParentguidNotLike(String value) {
            addCriterion("ParentGUID not like", value, "ParentGUID");
            return (Criteria) this;
        }

        public Criteria andParentguidIn(List<String> values) {
            addCriterion("ParentGUID in", values, "ParentGUID");
            return (Criteria) this;
        }

        public Criteria andParentguidNotIn(List<String> values) {
            addCriterion("ParentGUID not in", values, "ParentGUID");
            return (Criteria) this;
        }

        public Criteria andParentguidBetween(String value1, String value2) {
            addCriterion("ParentGUID between", value1, value2, "ParentGUID");
            return (Criteria) this;
        }

        public Criteria andParentguidNotBetween(String value1, String value2) {
            addCriterion("ParentGUID not between", value1, value2, "ParentGUID");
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
        
        		
        public Criteria andParentgroupidIsNull() {
            addCriterion("parentgroupid is null");
            return (Criteria) this;
        }

        public Criteria andParentgroupidIsNotNull() {
            addCriterion("parentgroupid is not null");
            return (Criteria) this;
        }

        public Criteria andParentgroupidEqualTo(Integer value) {
            addCriterion("parentgroupid =", value, "parentgroupid");
            return (Criteria) this;
        }

        public Criteria andParentgroupidNotEqualTo(Integer value) {
            addCriterion("parentgroupid <>", value, "parentgroupid");
            return (Criteria) this;
        }

        public Criteria andParentgroupidGreaterThan(Integer value) {
            addCriterion("parentgroupid >", value, "parentgroupid");
            return (Criteria) this;
        }

        public Criteria andParentgroupidGreaterThanOrEqualTo(Integer value) {
            addCriterion("parentgroupid >=", value, "parentgroupid");
            return (Criteria) this;
        }

        public Criteria andParentgroupidLessThan(Integer value) {
            addCriterion("parentgroupid <", value, "parentgroupid");
            return (Criteria) this;
        }

        public Criteria andParentgroupidLessThanOrEqualTo(Integer value) {
            addCriterion("parentgroupid <=", value, "parentgroupid");
            return (Criteria) this;
        }

        public Criteria andParentgroupidLike(Integer value) {
            addCriterion("parentgroupid like", value, "parentgroupid");
            return (Criteria) this;
        }

        public Criteria andParentgroupidNotLike(Integer value) {
            addCriterion("parentgroupid not like", value, "parentgroupid");
            return (Criteria) this;
        }

        public Criteria andParentgroupidIn(List<Integer> values) {
            addCriterion("parentgroupid in", values, "parentgroupid");
            return (Criteria) this;
        }

        public Criteria andParentgroupidNotIn(List<Integer> values) {
            addCriterion("parentgroupid not in", values, "parentgroupid");
            return (Criteria) this;
        }

        public Criteria andParentgroupidBetween(Integer value1, Integer value2) {
            addCriterion("parentgroupid between", value1, value2, "parentgroupid");
            return (Criteria) this;
        }

        public Criteria andParentgroupidNotBetween(Integer value1, Integer value2) {
            addCriterion("parentgroupid not between", value1, value2, "parentgroupid");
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