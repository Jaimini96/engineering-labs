#include "ring_buffer.hpp"
#include <cassert>
#include <memory>
#include <stdexcept>
#include <string>

struct Tracked { static inline int live=0; int value; explicit Tracked(int v):value(v){++live;} Tracked(Tracked&& o) noexcept:value(o.value){++live;} Tracked(const Tracked&)=delete; ~Tracked(){--live;} };
int main() {
    bool rejected=false; try { RingBuffer<int> invalid(0); } catch(const std::invalid_argument&) { rejected=true; } assert(rejected);
    RingBuffer<std::string> q(3); assert(q.capacity()==3); assert(q.empty());
    assert(q.try_push("a")); assert(q.try_push("b")); assert(q.try_push("c")); assert(!q.try_push("d"));
    assert(q.try_pop()=="a"); assert(q.try_push("d")); assert(q.try_pop()=="b"); assert(q.try_pop()=="c"); assert(q.try_pop()=="d"); assert(!q.try_pop());
    { RingBuffer<Tracked> objects(2); assert(objects.try_push(Tracked{1})); assert(objects.try_push(Tracked{2})); auto first=objects.try_pop(); assert(first->value==1); }
    assert(Tracked::live==0);
    RingBuffer<std::unique_ptr<int>> move_only(1); assert(move_only.try_push(std::make_unique<int>(42))); auto result=move_only.try_pop(); assert(**result==42);
}
