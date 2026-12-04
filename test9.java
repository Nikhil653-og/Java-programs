class triples{
    int num;
    String val;
    double pi=3.14;
    triples(int num,String val)
    {
        this.num=num;
        this.val=val;
    }
     int triple(int num)
    {
        return num*3;
    }
}
class cubes extends triples{
    cubes(int num,String val)
    {
        super(num,val);
    }
    int cube(int num)
    {
        return num*num*num;
    }
    void pimult(int num)
    {
        System.out.println("value:"+num*super.pi);
    }
    double pi=super.pi;
}
class quads extends cubes{
    quads(int num,String val)
    {
        super(num,val);
    }
    double quad(int num)
{
    return cube(num) * num * super.pi;
}
}
class test9{
    public static void main(String[] args) {
        cubes c = new cubes(4,"str");
        System.out.println(c.cube(c.triple(c.num)));
        int x = c.cube(c.triple(c.num));
        quads q = new quads(c.num,c.val);
        System.out.println(q.quad(q.num));
        c.pimult(c.num);
    }
}