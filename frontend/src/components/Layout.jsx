import Header from "./layout/Header/Header";

function Layout({ children }) {
  return (
    <div>
      <Header />
      <main className="container">{children}</main>
      <footer/>
    </div>
  );
}

export default Layout;
