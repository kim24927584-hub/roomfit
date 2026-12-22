import Footer from "./layout/Footer/Footer";
import Header from "./layout/Header/Header";

function Layout({ children }) {
  return (
    <div>
      <Header />
      <main className="container">{children}</main>
      <Footer/>
    </div>
  );
}

export default Layout;
