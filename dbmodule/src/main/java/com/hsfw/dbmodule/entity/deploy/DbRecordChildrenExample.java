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
public class DbRecordChildrenExample {

    protected String orderByClause;

    protected boolean distinct;

    protected List<Criteria> oredCriteria;

    public DbRecordChildrenExample() {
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
        		
        public Criteria andRecordsnameIsNull() {
            addCriterion("recordsname is null");
            return (Criteria) this;
        }

        public Criteria andRecordsnameIsNotNull() {
            addCriterion("recordsname is not null");
            return (Criteria) this;
        }

        public Criteria andRecordsnameEqualTo(String value) {
            addCriterion("recordsname =", value, "recordsname");
            return (Criteria) this;
        }

        public Criteria andRecordsnameNotEqualTo(String value) {
            addCriterion("recordsname <>", value, "recordsname");
            return (Criteria) this;
        }

        public Criteria andRecordsnameGreaterThan(String value) {
            addCriterion("recordsname >", value, "recordsname");
            return (Criteria) this;
        }

        public Criteria andRecordsnameGreaterThanOrEqualTo(String value) {
            addCriterion("recordsname >=", value, "recordsname");
            return (Criteria) this;
        }

        public Criteria andRecordsnameLessThan(String value) {
            addCriterion("recordsname <", value, "recordsname");
            return (Criteria) this;
        }

        public Criteria andRecordsnameLessThanOrEqualTo(String value) {
            addCriterion("recordsname <=", value, "recordsname");
            return (Criteria) this;
        }

        public Criteria andRecordsnameLike(String value) {
            addCriterion("recordsname like", value, "recordsname");
            return (Criteria) this;
        }

        public Criteria andRecordsnameNotLike(String value) {
            addCriterion("recordsname not like", value, "recordsname");
            return (Criteria) this;
        }

        public Criteria andRecordsnameIn(List<String> values) {
            addCriterion("recordsname in", values, "recordsname");
            return (Criteria) this;
        }

        public Criteria andRecordsnameNotIn(List<String> values) {
            addCriterion("recordsname not in", values, "recordsname");
            return (Criteria) this;
        }

        public Criteria andRecordsnameBetween(String value1, String value2) {
            addCriterion("recordsname between", value1, value2, "recordsname");
            return (Criteria) this;
        }

        public Criteria andRecordsnameNotBetween(String value1, String value2) {
            addCriterion("recordsname not between", value1, value2, "recordsname");
            return (Criteria) this;
        }
        
        		
        public Criteria andAcDbidIsNull() {
            addCriterion("AC_DBID is null");
            return (Criteria) this;
        }

        public Criteria andAcDbidIsNotNull() {
            addCriterion("AC_DBID is not null");
            return (Criteria) this;
        }

        public Criteria andAcDbidEqualTo(String value) {
            addCriterion("AC_DBID =", value, "AC_DBID");
            return (Criteria) this;
        }

        public Criteria andAcDbidNotEqualTo(String value) {
            addCriterion("AC_DBID <>", value, "AC_DBID");
            return (Criteria) this;
        }

        public Criteria andAcDbidGreaterThan(String value) {
            addCriterion("AC_DBID >", value, "AC_DBID");
            return (Criteria) this;
        }

        public Criteria andAcDbidGreaterThanOrEqualTo(String value) {
            addCriterion("AC_DBID >=", value, "AC_DBID");
            return (Criteria) this;
        }

        public Criteria andAcDbidLessThan(String value) {
            addCriterion("AC_DBID <", value, "AC_DBID");
            return (Criteria) this;
        }

        public Criteria andAcDbidLessThanOrEqualTo(String value) {
            addCriterion("AC_DBID <=", value, "AC_DBID");
            return (Criteria) this;
        }

        public Criteria andAcDbidLike(String value) {
            addCriterion("AC_DBID like", value, "AC_DBID");
            return (Criteria) this;
        }

        public Criteria andAcDbidNotLike(String value) {
            addCriterion("AC_DBID not like", value, "AC_DBID");
            return (Criteria) this;
        }

        public Criteria andAcDbidIn(List<String> values) {
            addCriterion("AC_DBID in", values, "AC_DBID");
            return (Criteria) this;
        }

        public Criteria andAcDbidNotIn(List<String> values) {
            addCriterion("AC_DBID not in", values, "AC_DBID");
            return (Criteria) this;
        }

        public Criteria andAcDbidBetween(String value1, String value2) {
            addCriterion("AC_DBID between", value1, value2, "AC_DBID");
            return (Criteria) this;
        }

        public Criteria andAcDbidNotBetween(String value1, String value2) {
            addCriterion("AC_DBID not between", value1, value2, "AC_DBID");
            return (Criteria) this;
        }

        public Criteria andAcGuidIsNull() {
            addCriterion("AC_GUID is null");
            return (Criteria) this;
        }

        public Criteria andAcGuidIsNotNull() {
            addCriterion("AC_GUID is not null");
            return (Criteria) this;
        }

        public Criteria andAcGuidEqualTo(String value) {
            addCriterion("AC_GUID =", value, "AC_GUID");
            return (Criteria) this;
        }

        public Criteria andAcGuidNotEqualTo(String value) {
            addCriterion("AC_GUID <>", value, "AC_GUID");
            return (Criteria) this;
        }

        public Criteria andAcGuidGreaterThan(String value) {
            addCriterion("AC_GUID >", value, "AC_GUID");
            return (Criteria) this;
        }

        public Criteria andAcGuidGreaterThanOrEqualTo(String value) {
            addCriterion("AC_GUID >=", value, "AC_GUID");
            return (Criteria) this;
        }

        public Criteria andAcGuidLessThan(String value) {
            addCriterion("AC_GUID <", value, "AC_GUID");
            return (Criteria) this;
        }

        public Criteria andAcGuidLessThanOrEqualTo(String value) {
            addCriterion("AC_GUID <=", value, "AC_GUID");
            return (Criteria) this;
        }

        public Criteria andAcGuidLike(String value) {
            addCriterion("AC_GUID like", value, "AC_GUID");
            return (Criteria) this;
        }

        public Criteria andAcGuidNotLike(String value) {
            addCriterion("AC_GUID not like", value, "AC_GUID");
            return (Criteria) this;
        }

        public Criteria andAcGuidIn(List<String> values) {
            addCriterion("AC_GUID in", values, "AC_GUID");
            return (Criteria) this;
        }

        public Criteria andAcGuidNotIn(List<String> values) {
            addCriterion("AC_GUID not in", values, "AC_GUID");
            return (Criteria) this;
        }

        public Criteria andAcGuidBetween(String value1, String value2) {
            addCriterion("AC_GUID between", value1, value2, "AC_GUID");
            return (Criteria) this;
        }

        public Criteria andAcGuidNotBetween(String value1, String value2) {
            addCriterion("AC_GUID not between", value1, value2, "AC_GUID");
            return (Criteria) this;
        }

        public Criteria andLoadoutIdIsNull() {
            addCriterion("Loadout_ID is null");
            return (Criteria) this;
        }

        public Criteria andLoadoutIdIsNotNull() {
            addCriterion("Loadout_ID is not null");
            return (Criteria) this;
        }

        public Criteria andLoadoutIdEqualTo(String value) {
            addCriterion("Loadout_ID =", value, "Loadout_ID");
            return (Criteria) this;
        }

        public Criteria andLoadoutIdNotEqualTo(String value) {
            addCriterion("Loadout_ID <>", value, "Loadout_ID");
            return (Criteria) this;
        }

        public Criteria andLoadoutIdGreaterThan(String value) {
            addCriterion("Loadout_ID >", value, "Loadout_ID");
            return (Criteria) this;
        }

        public Criteria andLoadoutIdGreaterThanOrEqualTo(String value) {
            addCriterion("Loadout_ID >=", value, "Loadout_ID");
            return (Criteria) this;
        }

        public Criteria andLoadoutIdLessThan(String value) {
            addCriterion("Loadout_ID <", value, "Loadout_ID");
            return (Criteria) this;
        }

        public Criteria andLoadoutIdLessThanOrEqualTo(String value) {
            addCriterion("Loadout_ID <=", value, "Loadout_ID");
            return (Criteria) this;
        }

        public Criteria andLoadoutIdLike(String value) {
            addCriterion("Loadout_ID like", value, "Loadout_ID");
            return (Criteria) this;
        }

        public Criteria andLoadoutIdNotLike(String value) {
            addCriterion("Loadout_ID not like", value, "Loadout_ID");
            return (Criteria) this;
        }

        public Criteria andLoadoutIdIn(List<String> values) {
            addCriterion("Loadout_ID in", values, "Loadout_ID");
            return (Criteria) this;
        }

        public Criteria andLoadoutIdNotIn(List<String> values) {
            addCriterion("Loadout_ID not in", values, "Loadout_ID");
            return (Criteria) this;
        }

        public Criteria andLoadoutIdBetween(String value1, String value2) {
            addCriterion("Loadout_ID between", value1, value2, "Loadout_ID");
            return (Criteria) this;
        }

        public Criteria andLoadoutIdNotBetween(String value1, String value2) {
            addCriterion("Loadout_ID not between", value1, value2, "Loadout_ID");
            return (Criteria) this;
        }


        public Criteria andLoadoutGuidIsNull() {
            addCriterion("Loadout_GUID is null");
            return (Criteria) this;
        }

        public Criteria andLoadoutGuidIsNotNull() {
            addCriterion("Loadout_GUID is not null");
            return (Criteria) this;
        }

        public Criteria andLoadoutGuidEqualTo(String value) {
            addCriterion("Loadout_GUID =", value, "Loadout_GUID");
            return (Criteria) this;
        }

        public Criteria andLoadoutGuidNotEqualTo(String value) {
            addCriterion("Loadout_GUID <>", value, "Loadout_GUID");
            return (Criteria) this;
        }

        public Criteria andLoadoutGuidGreaterThan(String value) {
            addCriterion("Loadout_GUID >", value, "Loadout_GUID");
            return (Criteria) this;
        }

        public Criteria andLoadoutGuidGreaterThanOrEqualTo(String value) {
            addCriterion("Loadout_GUID >=", value, "Loadout_GUID");
            return (Criteria) this;
        }

        public Criteria andLoadoutGuidLessThan(String value) {
            addCriterion("Loadout_GUID <", value, "Loadout_GUID");
            return (Criteria) this;
        }

        public Criteria andLoadoutGuidLessThanOrEqualTo(String value) {
            addCriterion("Loadout_GUID <=", value, "Loadout_GUID");
            return (Criteria) this;
        }

        public Criteria andLoadoutGuidLike(String value) {
            addCriterion("Loadout_GUID like", value, "Loadout_GUID");
            return (Criteria) this;
        }

        public Criteria andLoadoutGuidNotLike(String value) {
            addCriterion("Loadout_GUID not like", value, "Loadout_GUID");
            return (Criteria) this;
        }

        public Criteria andLoadoutGuidIn(List<String> values) {
            addCriterion("Loadout_GUID in", values, "Loadout_GUID");
            return (Criteria) this;
        }

        public Criteria andLoadoutGuidNotIn(List<String> values) {
            addCriterion("Loadout_GUID not in", values, "Loadout_GUID");
            return (Criteria) this;
        }

        public Criteria andLoadoutGuidBetween(String value1, String value2) {
            addCriterion("Loadout_GUID between", value1, value2, "Loadout_GUID");
            return (Criteria) this;
        }

        public Criteria andLoadoutGuidNotBetween(String value1, String value2) {
            addCriterion("Loadout_GUID not between", value1, value2, "Loadout_GUID");
            return (Criteria) this;
        }
        		
        public Criteria andReadytimeMinsIsNull() {
            addCriterion("readytimeMins is null");
            return (Criteria) this;
        }

        public Criteria andReadytimeMinsIsNotNull() {
            addCriterion("readytimeMins is not null");
            return (Criteria) this;
        }

        public Criteria andReadytimeMinsEqualTo(String value) {
            addCriterion("readytimeMins =", value, "readytimeMins");
            return (Criteria) this;
        }

        public Criteria andReadytimeMinsNotEqualTo(String value) {
            addCriterion("readytimeMins <>", value, "readytimeMins");
            return (Criteria) this;
        }

        public Criteria andReadytimeMinsGreaterThan(String value) {
            addCriterion("readytimeMins >", value, "readytimeMins");
            return (Criteria) this;
        }

        public Criteria andReadytimeMinsGreaterThanOrEqualTo(String value) {
            addCriterion("readytimeMins >=", value, "readytimeMins");
            return (Criteria) this;
        }

        public Criteria andReadytimeMinsLessThan(String value) {
            addCriterion("readytimeMins <", value, "readytimeMins");
            return (Criteria) this;
        }

        public Criteria andReadytimeMinsLessThanOrEqualTo(String value) {
            addCriterion("readytimeMins <=", value, "readytimeMins");
            return (Criteria) this;
        }

        public Criteria andReadytimeMinsLike(String value) {
            addCriterion("readytimeMins like", value, "readytimeMins");
            return (Criteria) this;
        }

        public Criteria andReadytimeMinsNotLike(String value) {
            addCriterion("readytimeMins not like", value, "readytimeMins");
            return (Criteria) this;
        }

        public Criteria andReadytimeMinsIn(List<String> values) {
            addCriterion("readytimeMins in", values, "readytimeMins");
            return (Criteria) this;
        }

        public Criteria andReadytimeMinsNotIn(List<String> values) {
            addCriterion("readytimeMins not in", values, "readytimeMins");
            return (Criteria) this;
        }

        public Criteria andReadytimeMinsBetween(String value1, String value2) {
            addCriterion("readytimeMins between", value1, value2, "readytimeMins");
            return (Criteria) this;
        }

        public Criteria andReadytimeMinsNotBetween(String value1, String value2) {
            addCriterion("readytimeMins not between", value1, value2, "readytimeMins");
            return (Criteria) this;
        }
        
        		
        public Criteria andParentrecordidIsNull() {
            addCriterion("parentrecordid is null");
            return (Criteria) this;
        }

        public Criteria andParentrecordidIsNotNull() {
            addCriterion("parentrecordid is not null");
            return (Criteria) this;
        }

        public Criteria andParentrecordidEqualTo(Integer value) {
            addCriterion("parentrecordid =", value, "parentrecordid");
            return (Criteria) this;
        }

        public Criteria andParentrecordidNotEqualTo(Integer value) {
            addCriterion("parentrecordid <>", value, "parentrecordid");
            return (Criteria) this;
        }

        public Criteria andParentrecordidGreaterThan(Integer value) {
            addCriterion("parentrecordid >", value, "parentrecordid");
            return (Criteria) this;
        }

        public Criteria andParentrecordidGreaterThanOrEqualTo(Integer value) {
            addCriterion("parentrecordid >=", value, "parentrecordid");
            return (Criteria) this;
        }

        public Criteria andParentrecordidLessThan(Integer value) {
            addCriterion("parentrecordid <", value, "parentrecordid");
            return (Criteria) this;
        }

        public Criteria andParentrecordidLessThanOrEqualTo(Integer value) {
            addCriterion("parentrecordid <=", value, "parentrecordid");
            return (Criteria) this;
        }

        public Criteria andParentrecordidLike(Integer value) {
            addCriterion("parentrecordid like", value, "parentrecordid");
            return (Criteria) this;
        }

        public Criteria andParentrecordidNotLike(Integer value) {
            addCriterion("parentrecordid not like", value, "parentrecordid");
            return (Criteria) this;
        }

        public Criteria andParentrecordidIn(List<Integer> values) {
            addCriterion("parentrecordid in", values, "parentrecordid");
            return (Criteria) this;
        }

        public Criteria andParentrecordidNotIn(List<Integer> values) {
            addCriterion("parentrecordid not in", values, "parentrecordid");
            return (Criteria) this;
        }

        public Criteria andParentrecordidBetween(Integer value1, Integer value2) {
            addCriterion("parentrecordid between", value1, value2, "parentrecordid");
            return (Criteria) this;
        }

        public Criteria andParentrecordidNotBetween(Integer value1, Integer value2) {
            addCriterion("parentrecordid not between", value1, value2, "parentrecordid");
            return (Criteria) this;
        }

        public Criteria andParentrecordguidIsNull() {
            addCriterion("ParentRecordGUID is null");
            return (Criteria) this;
        }

        public Criteria andParentrecordguidIsNotNull() {
            addCriterion("ParentRecordGUID is not null");
            return (Criteria) this;
        }

        public Criteria andParentrecordguidEqualTo(String value) {
            addCriterion("ParentRecordGUID =", value, "ParentRecordGUID");
            return (Criteria) this;
        }

        public Criteria andParentrecordguidNotEqualTo(String value) {
            addCriterion("ParentRecordGUID <>", value, "ParentRecordGUID");
            return (Criteria) this;
        }

        public Criteria andParentrecordguidGreaterThan(String value) {
            addCriterion("ParentRecordGUID >", value, "ParentRecordGUID");
            return (Criteria) this;
        }

        public Criteria andParentrecordguidGreaterThanOrEqualTo(String value) {
            addCriterion("ParentRecordGUID >=", value, "ParentRecordGUID");
            return (Criteria) this;
        }

        public Criteria andParentrecordguidLessThan(String value) {
            addCriterion("ParentRecordGUID <", value, "ParentRecordGUID");
            return (Criteria) this;
        }

        public Criteria andParentrecordguidLessThanOrEqualTo(String value) {
            addCriterion("ParentRecordGUID <=", value, "ParentRecordGUID");
            return (Criteria) this;
        }

        public Criteria andParentrecordguidLike(String value) {
            addCriterion("ParentRecordGUID like", value, "ParentRecordGUID");
            return (Criteria) this;
        }

        public Criteria andParentrecordguidNotLike(String value) {
            addCriterion("ParentRecordGUID not like", value, "ParentRecordGUID");
            return (Criteria) this;
        }

        public Criteria andParentrecordguidIn(List<String> values) {
            addCriterion("ParentRecordGUID in", values, "ParentRecordGUID");
            return (Criteria) this;
        }

        public Criteria andParentrecordguidNotIn(List<String> values) {
            addCriterion("ParentRecordGUID not in", values, "ParentRecordGUID");
            return (Criteria) this;
        }

        public Criteria andParentrecordguidBetween(String value1, String value2) {
            addCriterion("ParentRecordGUID between", value1, value2, "ParentRecordGUID");
            return (Criteria) this;
        }

        public Criteria andParentrecordguidNotBetween(String value1, String value2) {
            addCriterion("ParentRecordGUID not between", value1, value2, "ParentRecordGUID");
            return (Criteria) this;
        }

        public Criteria andChildguidIsNull() {
            addCriterion("Child_GUID is null");
            return (Criteria) this;
        }

        public Criteria andChildguidIsNotNull() {
            addCriterion("Child_GUID is not null");
            return (Criteria) this;
        }

        public Criteria andChildguidEqualTo(String value) {
            addCriterion("Child_GUID =", value, "Child_GUID");
            return (Criteria) this;
        }

        public Criteria andChildguidNotEqualTo(String value) {
            addCriterion("Child_GUID <>", value, "Child_GUID");
            return (Criteria) this;
        }

        public Criteria andChildguidGreaterThan(String value) {
            addCriterion("Child_GUID >", value, "Child_GUID");
            return (Criteria) this;
        }

        public Criteria andChildguidGreaterThanOrEqualTo(String value) {
            addCriterion("Child_GUID >=", value, "Child_GUID");
            return (Criteria) this;
        }

        public Criteria andChildguidLessThan(String value) {
            addCriterion("Child_GUID <", value, "Child_GUID");
            return (Criteria) this;
        }

        public Criteria andChildguidLessThanOrEqualTo(String value) {
            addCriterion("Child_GUID <=", value, "Child_GUID");
            return (Criteria) this;
        }

        public Criteria andChildguidLike(String value) {
            addCriterion("Child_GUID like", value, "Child_GUID");
            return (Criteria) this;
        }

        public Criteria andChildguidNotLike(String value) {
            addCriterion("Child_GUID not like", value, "Child_GUID");
            return (Criteria) this;
        }

        public Criteria andChildguidIn(List<String> values) {
            addCriterion("Child_GUID in", values, "Child_GUID");
            return (Criteria) this;
        }

        public Criteria andChildguidNotIn(List<String> values) {
            addCriterion("Child_GUID not in", values, "Child_GUID");
            return (Criteria) this;
        }

        public Criteria andChildguidBetween(String value1, String value2) {
            addCriterion("Child_GUID between", value1, value2, "Child_GUID");
            return (Criteria) this;
        }

        public Criteria andChildguidNotBetween(String value1, String value2) {
            addCriterion("Child_GUID not between", value1, value2, "Child_GUID");
            return (Criteria) this;
        }

        public Criteria andChildtypeIsNull() {
            addCriterion("Child_Type is null");
            return (Criteria) this;
        }

        public Criteria andChildtypeIsNotNull() {
            addCriterion("Child_Type is not null");
            return (Criteria) this;
        }

        public Criteria andChildtypeEqualTo(String value) {
            addCriterion("Child_Type =", value, "Child_Type");
            return (Criteria) this;
        }

        public Criteria andChildtypeNotEqualTo(String value) {
            addCriterion("Child_Type <>", value, "Child_Type");
            return (Criteria) this;
        }

        public Criteria andChildtypeGreaterThan(String value) {
            addCriterion("Child_Type >", value, "Child_Type");
            return (Criteria) this;
        }

        public Criteria andChildtypeGreaterThanOrEqualTo(String value) {
            addCriterion("Child_Type >=", value, "Child_Type");
            return (Criteria) this;
        }

        public Criteria andChildtypeLessThan(String value) {
            addCriterion("Child_Type <", value, "Child_Type");
            return (Criteria) this;
        }

        public Criteria andChildtypeLessThanOrEqualTo(String value) {
            addCriterion("Child_Type <=", value, "Child_Type");
            return (Criteria) this;
        }

        public Criteria andChildtypeLike(String value) {
            addCriterion("Child_Type like", value, "Child_Type");
            return (Criteria) this;
        }

        public Criteria andChildtypeNotLike(String value) {
            addCriterion("Child_Type not like", value, "Child_Type");
            return (Criteria) this;
        }

        public Criteria andChildtypeIn(List<String> values) {
            addCriterion("Child_Type in", values, "Child_Type");
            return (Criteria) this;
        }

        public Criteria andChildtypeNotIn(List<String> values) {
            addCriterion("Child_Type not in", values, "Child_Type");
            return (Criteria) this;
        }

        public Criteria andChildtypeBetween(String value1, String value2) {
            addCriterion("Child_Type between", value1, value2, "Child_Type");
            return (Criteria) this;
        }

        public Criteria andChildtypeNotBetween(String value1, String value2) {
            addCriterion("Child_Type not between", value1, value2, "Child_Type");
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