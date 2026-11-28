import contextlib, io, traceback, sys
def run(code):
    out = io.StringIO()
    count = 0
    def trace(frame, event, arg):
        nonlocal count
        count += 1
        if count > 100000:
            raise RuntimeError("Execution limit reached")
        return trace
    try:
        with contextlib.redirect_stdout(out), contextlib.redirect_stderr(out):
            sys.settrace(trace)
            exec(compile(code, "<playground>", "exec"), {"__name__": "__main__"})
    except BaseException:
        traceback.print_exc(file=out)
    finally:
        sys.settrace(None)
    return out.getvalue()[:20000] or "(No output)"
