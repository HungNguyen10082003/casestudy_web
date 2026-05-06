<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<main>
  <!-- HERO -->
  <section class="hero">
    <div class="container hero-grid">
      <div class="hero-content">
        <p class="badge">Mua sam thong minh 2026</p>
        <h1>Nang cap dien thoai dep, manh, dung gu cua ban</h1>

        <p class="hero-text">
          Chon ngay cac dong smartphone moi nhat voi ho tro tra gop 0%,
          bao hanh chinh hang va giao nhanh noi thanh trong 2 gio.
        </p>

        <form class="search-bar" action="${pageContext.request.contextPath}/product?action=search" method="get">
          <input name="keyword" type="text" placeholder="Tim iPhone, Samsung, Xiaomi..." />
          <button type="submit">Tim ngay</button>
        </form>

        <div class="hero-actions">
          <a href="${pageContext.request.contextPath}/product?action=list" class="btn btn-primary">Mua Ngay</a>
          <a href="${pageContext.request.contextPath}/product?action=list" class="btn btn-ghost">Xem San Pham</a>
        </div>

        <ul class="hero-stats">
          <li><strong>12K+</strong><span>Khach hang hai long</span></li>
          <li><strong>500+</strong><span>May ban moi thang</span></li>
          <li><strong>99%</strong><span>Danh gia 5 sao</span></li>
        </ul>
      </div>

      <div class="hero-card">
        <div class="phone-shape">
          <div class="camera"></div>
          <div class="screen-glow"></div>
        </div>
        <div class="price-tag">
          <span>Tu</span>
          <strong>7.990.000d</strong>
        </div>
        <div class="floating-chip chip-left">Freeship 2h</div>
        <div class="floating-chip chip-right">Tra gop 0%</div>
      </div>
    </div>
  </section>

  <!-- CATEGORIES -->
  <section id="danh-muc" class="categories section-block">
    <div class="container">
      <div class="section-head">
        <p class="section-kicker">Danh muc mua sam</p>
        <h2>Chon nhanh theo nhu cau</h2>
      </div>

      <div class="category-grid">
        <article class="category-card">
          <h3>Flagship</h3>
          <p>Hieu nang cao, camera dinh, man hinh dep.</p>
        </article>
        <article class="category-card">
          <h3>Gaming</h3>
          <p>Chip manh, tan nhiet tot, tan so quet cao.</p>
        </article>
        <article class="category-card">
          <h3>Camera Phone</h3>
          <p>Toi uu chup dem, quay 4K, selfie chat luong.</p>
        </article>
        <article class="category-card">
          <h3>Pin Trau</h3>
          <p>Pin lon 5000mAh+, sac nhanh, dung ca ngay.</p>
        </article>
      </div>
    </div>
  </section>

  <!-- BRANDS -->
  <section id="thuong-hieu" class="brands section-block">
    <div class="container">
      <p class="section-kicker">Thuong hieu noi bat</p>
      <div class="brand-list">
        <span>Apple</span>
        <span>Samsung</span>
        <span>Xiaomi</span>
        <span>OPPO</span>
        <span>vivo</span>
        <span>realme</span>
      </div>
    </div>
  </section>

  <!-- PRODUCTS -->
  <section id="san-pham" class="products section-block">
    <div class="container">

      <div class="section-head">
        <p class="section-kicker">San pham ban chay</p>
        <h2>Top smartphone duoc mua nhieu nhat</h2>
      </div>

      <div class="filter-row">
        <a class="filter-btn" href="${pageContext.request.contextPath}/products">Tat ca</a>
        <a class="filter-btn" href="${pageContext.request.contextPath}/products?brand=apple">Apple</a>
        <a class="filter-btn" href="${pageContext.request.contextPath}/products?brand=samsung">Samsung</a>
        <a class="filter-btn" href="${pageContext.request.contextPath}/products?brand=xiaomi">Xiaomi</a>
        <a class="filter-btn" href="${pageContext.request.contextPath}/products?brand=oppo">OPPO</a>
      </div>

      <div class="product-grid">

        <c:forEach var="product" items="${featuredProducts}">
          <article class="product-card" data-brand="${product.brand}">

            <img class="product-thumb"
                 src="${product.imagePath}"
                 alt="${product.name}" />

            <span class="tag">${product.tag}</span>

            <h3>${product.name}</h3>

            <p>${product.description}</p>

            <div class="price-row">
              <strong>
                <fmt:formatNumber value="${product.price}" type="number"/>d
              </strong>

              <a class="btn-buy"
                 href="${pageContext.request.contextPath}/products/detail?id=${product.id}">
                Chi tiet
              </a>
            </div>

          </article>
        </c:forEach>

      </div>

      <div class="section-cta-wrap">
        <a class="btn btn-ghost" href="${pageContext.request.contextPath}/products">
          Xem toan bo san pham
        </a>
      </div>

    </div>
  </section>

  <!-- ACCESSORY -->
  <section class="accessory section-block">
    <div class="container">
      <div class="section-head">
        <p class="section-kicker">Combo phu kien</p>
        <h2>Ban chay trong tuan</h2>
      </div>

      <div class="accessory-grid">
        <article class="accessory-card">
          <h3>Tai nghe TWS</h3>
          <p>Tu dong ket noi, chong on chu dong, pin 28 gio.</p>
          <strong>1.290.000d</strong>
        </article>
        <article class="accessory-card">
          <h3>Cu sac GaN 65W</h3>
          <p>Sac nhanh da thiet bi, gon nhe, an toan nhiet do.</p>
          <strong>690.000d</strong>
        </article>
        <article class="accessory-card">
          <h3>Pin du phong 20.000mAh</h3>
          <p>PD 22.5W, man hinh LED, sac nhanh 2 chieu.</p>
          <strong>790.000d</strong>
        </article>
      </div>
    </div>
  </section>

  <!-- REVIEWS -->
  <section id="danh-gia" class="reviews section-block">
    <div class="container">
      <div class="section-head">
        <p class="section-kicker">Danh gia khach hang</p>
        <h2>Phan hoi thuc te sau khi mua</h2>
      </div>

      <div class="review-grid">
        <blockquote class="review-card">
          <p>"Dat hang buoi sang, 2 tieng sau co may."</p>
          <cite>- Minh Quan</cite>
        </blockquote>
      </div>
    </div>
  </section>

  <!-- NEWS -->
  <section class="news section-block">
    <div class="container">
      <div class="section-head">
        <p class="section-kicker">Tin cong nghe</p>
        <h2>Cap nhat xu huong smartphone moi</h2>
      </div>
    </div>
  </section>

</main>
