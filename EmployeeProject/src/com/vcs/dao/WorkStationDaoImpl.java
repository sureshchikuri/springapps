package com.vcs.dao;

import java.util.List;

import org.hibernate.criterion.Restrictions;
import org.springframework.orm.hibernate3.support.HibernateDaoSupport;

import com.vcs.hibernate.Workstationlov;

public class WorkStationDaoImpl extends HibernateDaoSupport implements
		WorkStationDao {

	@Override
	public List getTypeList(Workstationlov workstationlov) {

		return getHibernateTemplate().findByCriteria(
                org.hibernate.criterion.DetachedCriteria.forClass(Workstationlov.class)
                        .add(Restrictions.eq("type", "ws_type")));
	}

	@Override
	public List getCommonList(Workstationlov workstationlov) {

		return getHibernateTemplate().findByCriteria(
                org.hibernate.criterion.DetachedCriteria.forClass(Workstationlov.class)
                        .add(Restrictions.eq("type", "YN")));
	}

}
