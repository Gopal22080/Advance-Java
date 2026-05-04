
package com.example.demo.service;

import java.util.List;

import com.example.demo.model.Categorys;

public interface CategoryService {

		public Categorys create(Categorys c);
		public List<Categorys> list();
		public Categorys retrieve(int cid);
		public Categorys update(Categorys c, int id);
		public void destroy(int id);
}
