create database QLLuongSanPhamQuanAoPoLa

use QLLuongSanPhamQuanAoPoLa
select max(maNV) from NVHC
create table NVHC(
maNV varchar(255) primary key,
tenNV nvarchar(50) null, 
CMND nvarchar(30) null,
ngaySinh date null,
gioiTinh nvarchar(10) null,
diaChi nvarchar(100) null,
sDT nvarchar(20) null,
maPB nvarchar(50) null,
phongBan nvarchar(50) null,
luongCoBan float null,
heSoLuong float null,
images image null
)

create table CN(
maCN nvarchar(255) primary key,
tenCN nvarchar(50) null, 
CMND nvarchar(30) null,
ngaySinh date null,
gioiTinh nvarchar(10) null,
diaChi nvarchar(100) null,
sDT nvarchar(20) null,
luongcb nvarchar(50) null,
phuCap nvarchar(50) null,
images image null
)


create table TaiKhoan(
TAIKHOAN varchar(50) not null primary key ,
MATKHAU char(30) null,
NHAPLAIMATKHAU char(30) null,
GMAIL nchar(50) null
)
create table ChamCongNVHC(
maNV nvarchar(50) not null,
tenNV nvarchar(50) null,
maCa nvarchar(50) primary key,
caLam nvarchar(50) null,
gioLam nvarchar(50) null,
luongTheoCa float null,
ngayCham date null,
trangThai nvarchar(50) null
)
create table SanPham(
maSP nvarchar(50) primary key,
tenSP nvarchar(50) null,
loaiSP nvarchar (50) null,
soLuong int null,
chatLieu nvarchar(50) null
)
create table TinhLuongNVHC(
maLuong nvarchar(50) primary key not null,
maNV nvarchar(50) null,
tenNV nvarchar(50) null,
luongCB float null,
hSL float null,
phuCap float null,
thangLuong nvarchar(50) null,
namLuong nvarchar(50) null,
tongNgayCong float null,
ngayTangca float null,
ngayNghicophep float null,
ngayNghikhongphep float null,
thucLanh float null,
)
create table CongDoanSanPham(
maSP nvarchar(50) null,
tenSP nvarchar(50) null,
maCongDoan nvarchar(50) primary key,
tenCongDoan nvarchar (50) null,
giaCongDoan float  null,
soLuong int null,
thoiGian1cd int null,
)
create table PhanCong(
maCN nvarchar(50) null,
tenCN nvarchar(50) null,
maPhanCong nvarchar(50) primary key,
maCongDoan nvarchar(50) null,
tenCongDoan nvarchar(50) null,
tenSanPham nvarchar(50) null,
soLuong int null , 
maSanPham nvarchar(50) null
)

create table ChamCongCN(
maCN nvarchar(50) null,
tenCN nvarchar(50) null,
maChamCong nvarchar(50) primary key,
tenSP nvarchar(50) null,
tenCongDoan nvarchar(50) null,
donGia float null,
ngayCham date null,
caLam nvarchar(50) null,
gioLam nvarchar(50) null,
soLuongHoanThanh int null,
soTiengLamViec int null,
luongSanPham float null,
nangXuat float null
)


create table luongCN(
maLuong nvarchar(50) primary key,
maCN nvarchar(50) null,
tenCN nvarchar(50) null,
luongCB float null,
phuCap float null,
thang nvarchar(50) null,
nam nvarchar(50) null,
luong float null,
soLuongCongHoanThanh int null,
thucLanh float null
)
create table TaiKhoan(
tenTK nvarchar(50) primary key,
matKhau nvarchar(50) not null,
tenNVQL nvarchar(50) null



)
create table Quanlyadmin(
id int primary key,
	PCNVHC int null,
      HSLTCNVHC float null,
      PCCN int null,
    A float null,
      B float null,
      C float null,
      D float null
)
select * from Quanlyadmin

select sum(soLuongHoanThanh) from ChamCongCN where maCN='CN002'  and  ngayCham BETWEEN CAST('2022-09-01' AS DATE) AND CAST('2022-10-01' AS DATE)
SELECT  COUNT( *)  FROM ChamCongNVHC WHERE maNV like 'NV001'and trangThai ='OK' and  ngayCham BETWEEN CAST('2022-10-01' AS DATE) AND CAST('2022-11-01' AS DATE);
select *from SanPham
select *from CN
select *from NVHC
select *from TaiKhoan
select *from TinhLuongNVHC
select *from PhanCong

select * from ChamCongNVHC
select sum(luongSanPham) as Luong from ChamCongCN where maCN='CN001'  and  ngayCham BETWEEN CAST('2022-11-01' AS DATE) AND CAST('2022-12-01' AS DATE)
select count(*) from ChamCongNVHC where maNV='NV001'  and  ngayCham BETWEEN CAST('2022-11-01' AS DATE) AND CAST('2022-12-01' AS DATE) and trangThai='K' 
select *from TinhLuongNVHC where maLuong = 'L0005' or thangLuong='01' and namLuong='2022'
select tenCongDoan, tenSanPham, maSanPham  from PhanCong where maCongDoan = 'MU-01' and maCN='CN001'